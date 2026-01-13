package serratec.info4.redes_socias.service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import serratec.info4.redes_socias.dto.*;
import serratec.info4.redes_socias.entity.Profile;
import serratec.info4.redes_socias.entity.Users;
import serratec.info4.redes_socias.entity.UsersProfile;
import serratec.info4.redes_socias.entity.UsersProfilePK;
import serratec.info4.redes_socias.exception.*;
import serratec.info4.redes_socias.repository.CustomerRepository;
import serratec.info4.redes_socias.repository.EmployeeRepository;
import serratec.info4.redes_socias.repository.InfluencerRepository;
import serratec.info4.redes_socias.repository.ProfileRepository;
import serratec.info4.redes_socias.repository.UsersRepository;
import serratec.info4.redes_socias.security.JwtUtil;

import java.util.*;
import java.util.stream.Collectors;

@Service
public class UsersService {
    @Autowired
    private UsersRepository usersRepository;
    @Autowired
    private BCryptPasswordEncoder bCryptPasswordEncoder;

    @Autowired
    private ProfileRepository profileRepository;
    @Autowired
    private EmailService emailService;

    @Autowired
    private JwtUtil jwtUtil;
    
    @Autowired
    private CustomerRepository customerRepository;
    
    @Autowired
    private EmployeeRepository employeeRepository;
    
    @Autowired
    private InfluencerRepository influencerRepository;

    public ResponseEntity<List<UsersResponseDTO>> getAllUsers() {
        List<Users> optionalUsers = usersRepository.findAll();
        List<UsersResponseDTO> usersResponseDTOList = new ArrayList<>();

        for(Users users: optionalUsers) {
            usersResponseDTOList.add(new UsersResponseDTO(users));
        }

        return ResponseEntity.ok().body(usersResponseDTOList);
    }

    public ResponseEntity<UsersResponseDTO> updateUser(UserProfileRequestDTO userProfileRequestDTO, Long id) {
        Users user = usersRepository.findById(id)
                .orElseThrow(() -> new UserNotFoundException("Usuário não encontrado"));

        if (userProfileRequestDTO.getProfiles() == null) {
            throw new RuntimeException("A lista de perfis não pode ser nula");
        }

        Set<Long> idsDesejados = new HashSet<>();
        for (UsersProfile item : userProfileRequestDTO.getProfiles()) {
            if (item != null && item.getId() != null && item.getId().getProfile() != null) {
                idsDesejados.add(item.getId().getProfile().getId());
            }
        }

        String perfilInicialNome = identificarPerfilInicial(user);
        final Long perfilInicialId;
        if (perfilInicialNome != null) {
            Optional<Profile> perfilInicialOpt = profileRepository.getProfile(perfilInicialNome);
            perfilInicialId = perfilInicialOpt.map(Profile::getId).orElse(null);
        } else {
            perfilInicialId = null;
        }


        Set<Long> idsExistentes = user.getProfiles().stream()
                .map(p -> p.getId().getProfile().getId())
                .collect(Collectors.toSet());

        boolean perfilInicialNaLista = perfilInicialId != null && idsDesejados.contains(perfilInicialId);
        
        long perfisNovos = idsDesejados.stream()
                .filter(idPerfil -> !idsExistentes.contains(idPerfil))
                .count();
        
        long perfisExistentesNaLista = idsExistentes.stream()
                .filter(idsDesejados::contains)
                .count();
        
        // Total de perfis após a operação
        int totalPerfisAposOperacao = (int) (perfisExistentesNaLista + perfisNovos);

        user.getProfiles().removeIf(existingProfile -> {
            Long profileId = existingProfile.getId().getProfile().getId();
            // Não remove se estiver na lista desejada
            if (idsDesejados.contains(profileId)) {
                return false;
            }
            if (perfilInicialId != null && profileId.equals(perfilInicialId) && !perfilInicialNaLista) {
                if (totalPerfisAposOperacao == 0) {
                    return false;
                }
            }
            return true;
        });

        for (Long idPerfilDesejado : idsDesejados) {
            boolean jaPossui = user.getProfiles().stream()
                    .anyMatch(p -> p.getId().getProfile().getId().equals(idPerfilDesejado));

            if (!jaPossui) {
                Profile perfil = profileRepository.findById(idPerfilDesejado)
                        .orElseThrow(() -> new RuntimeException("Perfil não existe"));

                UsersProfile novoVinculo = new UsersProfile();

                UsersProfilePK pk = new UsersProfilePK();
                pk.setUsers(user);
                pk.setProfile(perfil);

                novoVinculo.setId(pk);
                novoVinculo.getId().setUsers(user);
                novoVinculo.getId().setProfile(perfil);

                user.getProfiles().add(novoVinculo);
            }
        }

        // Garante que o usuário sempre tenha pelo menos um perfil
        if (user.getProfiles().isEmpty()) {
            throw new RuntimeException("O usuário deve ter pelo menos um perfil");
        }

        usersRepository.save(user);

        return ResponseEntity.ok().body(new UsersResponseDTO(user));
    }


    private String identificarPerfilInicial(Users user) {
        if (customerRepository.findCustomerByUsers_Email(user.getEmail()).isPresent()) {
            return "CLIENTE";
        } else if (employeeRepository.findEmployeeByUsers_Email(user.getEmail()).isPresent()) {
            return "ADMIN";
        } else if (influencerRepository.findInfluencerByUsers_Email(user.getEmail()).isPresent()) {
            return "INFLUENCER";
        }
        return null;
    }


    @Transactional
    public ResponseEntity<UsersPasswordDTO> updatePasswordEmployee(UsersPasswordDTO usersPasswordDTO, String token) {
        if (!jwtUtil.isValidToken(token)) {
            throw new TokenValidationException("Token de recuperação inválido ou expirado.");
        }

        String username = jwtUtil.getUsername(token);

        Users users = usersRepository.findByEmail(username)
                .orElseThrow(() -> new CustomerNotFoundException("Usuário não encontrado para o token fornecido."));

        if (!usersPasswordDTO.getSenha().equals(usersPasswordDTO.getConfirmaSenha())) {
            throw new PasswordException("As senhas não conferem.");
        }

        String novaSenhaCriptografada = bCryptPasswordEncoder.encode(usersPasswordDTO.getSenha());

        if (bCryptPasswordEncoder.matches(usersPasswordDTO.getSenha(), users.getSenha())) {
            throw  new PasswordEqualsPrevious("A nova senha nao pode ser igual a senha anterior!");
        }

        users.setSenha(novaSenhaCriptografada);

        usersRepository.save(users);

        EmailDTO emailDTO = new EmailDTO();
        emailDTO.setPara(users.getEmail());
        emailDTO.setAssunto("Senha alterada com Sucesso!");
        emailDTO.setMensagem("A sua senha foi alterada com sucesso!");
        emailService.enviarEmail(emailDTO);

        return ResponseEntity.ok().body(new UsersPasswordDTO(users));
    }
}
