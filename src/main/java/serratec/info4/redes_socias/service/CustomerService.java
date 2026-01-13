package serratec.info4.redes_socias.service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import serratec.info4.redes_socias.dto.CustomerRequestDTO;
import serratec.info4.redes_socias.dto.CustomerResponseDTO;
import serratec.info4.redes_socias.dto.CustomerUpdateDTO;
import serratec.info4.redes_socias.entity.Customer;
import serratec.info4.redes_socias.entity.Profile;
import serratec.info4.redes_socias.entity.Users;
import serratec.info4.redes_socias.entity.UsersProfile;
import serratec.info4.redes_socias.exception.*;
import serratec.info4.redes_socias.repository.CustomerRepository;
import serratec.info4.redes_socias.repository.ProfileRepository;
import serratec.info4.redes_socias.repository.UsersRepository;
import serratec.info4.redes_socias.security.JwtUtil;

import java.time.LocalDate;
import java.util.*;

@Service
public class CustomerService {

    @Autowired
    private CustomerRepository customerRepository;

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

    public ResponseEntity<List<CustomerResponseDTO>> getAllCustomer() {
       List<Customer> customers = customerRepository.findAll();
       List<CustomerResponseDTO> customerResponseDTOS = new ArrayList<>();

       for (Customer customer : customers) {
           customerResponseDTOS.add(new CustomerResponseDTO(customer));
       }
        return ResponseEntity.ok().body(customerResponseDTOS);
    }

    public ResponseEntity<CustomerResponseDTO> getCustomer(Long id) {
        Optional<Customer> optionalCustomer = customerRepository.findById(id);

        if(optionalCustomer.isPresent()) {
        return ResponseEntity.ok().body(new CustomerResponseDTO(optionalCustomer.get()));
        }
        return ResponseEntity.notFound().build();
    }

    @Transactional
    public CustomerResponseDTO registerCustomer(CustomerRequestDTO customerRequestDTO) {
        Optional<Users> usersOptional = usersRepository.findByEmail(customerRequestDTO.getUsers().getEmail());
        Optional<Profile> profileOptional = profileRepository.getProfile("CLIENTE");

        if (usersOptional.isPresent()) {
            throw new CustomerDuplicateException("Cliente ja cadastrado!");
        }

        if(!customerRequestDTO.getUsers().getSenha().equals(customerRequestDTO.getUsers().getConfirmaSenha())) {
            throw  new PasswordException("O campo senha e confirma senha não são iguais!");
        }

        Customer customer = new Customer();
        Users users = new Users();

        customer.setNome(customerRequestDTO.getNome());
        customer.setSobrenome(customerRequestDTO.getSobrenome());
        users.setEmail(customerRequestDTO.getUsers().getEmail());
        users.setContato(customerRequestDTO.getUsers().getContato());
        users.setSenha(bCryptPasswordEncoder.encode(customerRequestDTO.getUsers().getSenha()));
        customer.setUsers(users);

        if(!profileOptional.isPresent()){
            throw new ProfileNotFoundExcpetion("Perfil não cadastrado!");
        }

        Profile perfil = profileRepository.getProfile("CLIENTE").get();

        Set<UsersProfile> usersProfileSet = new HashSet<>();
        UsersProfile usersProfile = new UsersProfile(perfil, users, LocalDate.now());
        usersProfileSet.add(usersProfile);

        users.setProfiles(usersProfileSet);

        customerRepository.save(customer);
        emailService.enviarEmailRecuperacaoSenha(users.getEmail(), jwtUtil.generateToken(users.getEmail()));

        CustomerResponseDTO customerResponseDTO = new CustomerResponseDTO(customer);

        return customerResponseDTO;
    }

    public ResponseEntity<CustomerUpdateDTO> updateCustomer( CustomerUpdateDTO dto, Long id) {
        Customer customer = customerRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Cliente não encontrado"));

        if (dto.getNome() != null) customer.setNome(dto.getNome());
        if (dto.getSobrenome() != null) customer.setSobrenome(dto.getSobrenome());

        Users usuarioBanco = customer.getUsers();

        if (dto.getUsers() != null) {
            if (dto.getUsers().getEmail() != null) {
                usuarioBanco.setEmail(dto.getUsers().getEmail());
            }
            if (dto.getUsers().getContato() != null) {
                usuarioBanco.setContato(dto.getUsers().getContato());
            }
        }
        customerRepository.save(customer);
      return ResponseEntity.ok().body(new CustomerUpdateDTO(customer));
    }

    @Transactional
    public ResponseEntity<Void> removeCustomer(Long id) {
        if(!customerRepository.existsById(id)) {
            return ResponseEntity.notFound().build();
        }
        customerRepository.deleteById(id);
        return ResponseEntity.noContent().build();
    }

}
