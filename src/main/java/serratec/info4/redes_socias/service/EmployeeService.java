package serratec.info4.redes_socias.service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import serratec.info4.redes_socias.dto.*;
import serratec.info4.redes_socias.entity.*;
import serratec.info4.redes_socias.exception.*;
import serratec.info4.redes_socias.repository.EmployeeRepository;
import serratec.info4.redes_socias.repository.ProfileRepository;
import serratec.info4.redes_socias.repository.UsersRepository;
import serratec.info4.redes_socias.security.JwtUtil;

import java.time.LocalDate;
import java.util.*;

@Service
public class EmployeeService {

    @Autowired
    private EmployeeRepository employeeRepository;

    @Autowired
    private ProfileRepository profileRepository;

    @Autowired
    private UsersRepository usersRepository;
    @Autowired
    private BCryptPasswordEncoder bCryptPasswordEncoder;

    @Autowired
    private EmailService emailService;
    @Autowired
    private JwtUtil jwtUtil;


    public ResponseEntity<List<EmployeeResponseDTO>> getAllEmployee() {
        List<Employee> employees = employeeRepository.findAll();
        List<EmployeeResponseDTO> employeeResponseDTOS = new ArrayList<>();

        for (Employee employee : employees) {
            employeeResponseDTOS.add(new EmployeeResponseDTO(employee));
        }
        return ResponseEntity.ok().body(employeeResponseDTOS);
    }

    public ResponseEntity<EmployeeResponseDTO> getEmployee(Long id) {
        Optional<Employee> optionalEmployee = employeeRepository.findById(id);

        if(optionalEmployee.isPresent()) {
            return ResponseEntity.ok().body(new EmployeeResponseDTO(optionalEmployee.get()));
        }
        return ResponseEntity.notFound().build();
    }


    @Transactional
    public EmployeeResponseDTO registerEmployee(EmployeeRequestDTO employeeRequestDTO) {

        Optional<Users> optionalEmployee = usersRepository.findByEmail(employeeRequestDTO.getUsers().getEmail());
        Optional<Profile> profileOptional = profileRepository.getProfile("ADMIN");

        if (optionalEmployee.isPresent()) {
            throw new EmployeeDuplicateException("ADMIN ja cadastrado!");
        }

        if(!employeeRequestDTO.getUsers().getSenha().equals(employeeRequestDTO.getUsers().getConfirmaSenha())) {
            throw  new PasswordException("O campo senha e confirma senha não são iguais!");
        }

        Employee employeeNew = new Employee();
        Users users = new Users();

        employeeNew.setNome(employeeRequestDTO.getNome());
        employeeNew.setSobrenome(employeeRequestDTO.getSobrenome());

        users.setEmail(employeeRequestDTO.getUsers().getEmail());
        users.setContato(employeeRequestDTO.getUsers().getContato());
        users.setSenha(bCryptPasswordEncoder.encode(employeeRequestDTO.getUsers().getSenha()));
        employeeNew.setUsers(users);

        if(!profileOptional.isPresent()){
            throw new ProfileNotFoundExcpetion("Perfil não cadastrado!");
        }

        Set<UsersProfile> usersProfileSet = new HashSet<>();

        Profile perfil = profileRepository.getProfile("ADMIN").get();

        UsersProfile usersProfile = new UsersProfile(perfil, users, LocalDate.now());
        usersProfileSet.add(usersProfile);

        employeeNew.getUsers().setProfiles(usersProfileSet);
        employeeNew.getUsers().setSenha(bCryptPasswordEncoder.encode(employeeRequestDTO.getUsers().getSenha()));

        employeeRepository.save(employeeNew);

        EmployeeResponseDTO employeeResponseDTO = new EmployeeResponseDTO(employeeNew);
        return employeeResponseDTO;
    }

    @Transactional
    public ResponseEntity<EmployeeUpdateDTO> updateEmployee(EmployeeUpdateDTO employeeUpdateDTO, Long id){

        if(!employeeRepository.existsById(id)){
            throw new EmployeeNotFoundException("O funcionario informado não existe");
        }

        Employee employeeNew = employeeRepository.findById(id).get();
        employeeNew.setNome(employeeUpdateDTO.getNome());
        employeeNew.setSobrenome(employeeUpdateDTO.getSobrenome());

        employeeNew.getUsers().setEmail(employeeUpdateDTO.getUsers().getEmail());

        employeeRepository.save(employeeNew);
        return ResponseEntity.ok().body(new EmployeeUpdateDTO(employeeNew)) ;
    }

    @Transactional
    public ResponseEntity<Void> removeEmployee(Long id) {
        if(!employeeRepository.existsById(id)) {
            return ResponseEntity.notFound().build();
        }
        employeeRepository.deleteById(id);
        return ResponseEntity.noContent().build();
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
