package serratec.info4.redes_socias.service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import serratec.info4.redes_socias.dto.*;
import serratec.info4.redes_socias.entity.*;
import serratec.info4.redes_socias.exception.*;
import serratec.info4.redes_socias.repository.InfluencerRepository;
import serratec.info4.redes_socias.repository.MetricsRepository;
import serratec.info4.redes_socias.repository.ProfileRepository;
import serratec.info4.redes_socias.repository.UsersRepository;
import serratec.info4.redes_socias.security.JwtUtil;

import java.time.LocalDate;
import java.util.*;

@Service
public class InfluencerService {

    @Autowired
    private InfluencerRepository influencerRepository;

    @Autowired
    private ProfileRepository profileRepository;

    @Autowired
    private UsersRepository usersRepository;

    @Autowired
    private MetricsRepository metricsRepository;
    @Autowired
    private BCryptPasswordEncoder bCryptPasswordEncoder;

    @Autowired
    private EmailService emailService;

    @Autowired
    private JwtUtil jwtUtil;

    public ResponseEntity<List<InfluencerResponseDTO>> getAllInfluencers() {
        List<Influencer> influencerList = influencerRepository.findAll();
        List<InfluencerResponseDTO> influencerResponseDTOS = new ArrayList<>();

        for (Influencer influencer: influencerList) {
            influencerResponseDTOS.add(new InfluencerResponseDTO(influencer));
        }
        return ResponseEntity.ok().body(influencerResponseDTOS);
    }

    public ResponseEntity<InfluencerResponseDTO> getInfluencers(Long id){
        Optional<Influencer> optionalInfluencer = influencerRepository.findById(id);
        if (!optionalInfluencer.isPresent()) {
            throw new InfluencerException("Influencer não encontrado!");
        }
        return ResponseEntity.ok().body(new InfluencerResponseDTO(optionalInfluencer.get()));
    }

    @Transactional
    public InfluencerResponseDTO registerInfluencer(InfluencerRequestDTO influencerRequestDTO) {

        Optional<Users> optionalInfluencer = usersRepository.findByEmail(influencerRequestDTO.getUsers().getEmail());
        Optional<Profile> profileOptional = profileRepository.getProfile("INFLUENCER");

        if (optionalInfluencer.isPresent()) {
            throw new InfluencerException("O influencer já possui cadastro!");
        }

        if(!influencerRequestDTO.getUsers().getSenha().equals(influencerRequestDTO.getUsers().getConfirmaSenha())) {
            throw  new PasswordException("O campo senha e confirma senha não são iguais!");
        }

        Influencer  influencer = new Influencer();
        Users users = new Users();

        influencer.setNome(influencerRequestDTO.getNome());
        influencer.setPerfilSocial(influencerRequestDTO.getPerfilSocial());
        influencer.setSegmentacao(influencerRequestDTO.getSegmentacao());

        users.setContato(influencerRequestDTO.getUsers().getContato());
        users.setEmail(influencerRequestDTO.getUsers().getEmail());
        users.setSenha(influencerRequestDTO.getUsers().getSenha());
        users.setProfiles(influencerRequestDTO.getUsers().getProfiles());


        if(!profileOptional.isPresent()){
            throw new ProfileNotFoundExcpetion("Perfil não cadastrado!");
        }
        Profile perfil = profileRepository.getProfile("INFLUENCER").get();

        Set<UsersProfile> usersProfileSet = new HashSet<>();

        UsersProfile usersProfile = new UsersProfile(perfil,users, LocalDate.now());
        usersProfileSet.add(usersProfile);

        users.setProfiles(usersProfileSet);
        influencer.setUsers(users);

        influencer.getUsers().setSenha(bCryptPasswordEncoder.encode(influencerRequestDTO.getUsers().getSenha()));
        influencerRepository.save(influencer);
        emailService.enviarEmailRecuperacaoSenha(influencerRequestDTO.getUsers().getEmail(), jwtUtil.generateToken(influencerRequestDTO.getUsers().getEmail()));

        InfluencerResponseDTO influencerResponseDTO = new InfluencerResponseDTO(influencer);
        return influencerResponseDTO;
    }



    @Transactional
    public ResponseEntity<InfluencerUpdateDTO> updateInfluencer(InfluencerUpdateDTO influencerUpdateDTO, Long id){

        if(!influencerRepository.existsById(id)){
            throw new EmployeeNotFoundException("O influencer informado não existe");
        }

        Influencer influencer = influencerRepository.findById(id).get();
        influencer.setNome(influencerUpdateDTO.getNome());

        influencer.getUsers().setEmail(influencerUpdateDTO.getUsers().getEmail());

        influencerRepository.save(influencer);
        return ResponseEntity.ok().body(new InfluencerUpdateDTO(influencer)) ;
    }


    @Transactional
    public ResponseEntity<Void> deleteInfluencer(Long id) {
        Optional<Influencer> optionalInfluencer = influencerRepository.findById(id);

        if (!optionalInfluencer.isPresent()) {
            throw  new InfluencerException("Influenciador não encontrado!");
        }

        influencerRepository.deleteById(id);

        return ResponseEntity.noContent().build();
    }

}
