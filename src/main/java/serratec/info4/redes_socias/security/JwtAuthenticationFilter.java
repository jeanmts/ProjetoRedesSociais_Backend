package serratec.info4.redes_socias.security;

import java.io.IOException;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Map;
import java.util.Optional;


import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.AuthenticationException;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.web.authentication.UsernamePasswordAuthenticationFilter;

import com.fasterxml.jackson.databind.ObjectMapper;

import jakarta.servlet.FilterChain;
import jakarta.servlet.ServletException;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import serratec.info4.redes_socias.dto.*;
import serratec.info4.redes_socias.entity.Customer;
import serratec.info4.redes_socias.entity.Employee;
import serratec.info4.redes_socias.entity.Influencer;
import serratec.info4.redes_socias.entity.Users;
import serratec.info4.redes_socias.repository.CustomerRepository;
import serratec.info4.redes_socias.repository.EmployeeRepository;
import serratec.info4.redes_socias.repository.InfluencerRepository;
import serratec.info4.redes_socias.repository.UsersRepository;

public class JwtAuthenticationFilter  extends UsernamePasswordAuthenticationFilter {

    private AuthenticationManager authenticationManager;
    private JwtUtil jwtUtil;

    private CustomerRepository customerRepository;
    private EmployeeRepository employeeRepository;
    private InfluencerRepository influencerRepository;

    private UsersRepository usersRepository;
    public JwtAuthenticationFilter(AuthenticationManager authenticationManager,
                                   JwtUtil jwtUtil,
                                   UsersRepository usersRepository,
                                   CustomerRepository customerRepository, // Novo
                                   EmployeeRepository employeeRepository,
                                   InfluencerRepository influencerRepository
    ) { // Novo

        this.authenticationManager = authenticationManager;
        this.jwtUtil = jwtUtil;
        this.usersRepository = usersRepository;

        // 3. ATRIBUA OS VALORES
        this.customerRepository = customerRepository;
        this.employeeRepository = employeeRepository;
        this.influencerRepository =influencerRepository;

        setFilterProcessesUrl("/login");
    }

    @Override
    public Authentication attemptAuthentication(HttpServletRequest request, HttpServletResponse response) throws AuthenticationException {
        try {
            LoginDTO loginDTO = new ObjectMapper().readValue(request.getInputStream(), LoginDTO.class);
            UsernamePasswordAuthenticationToken authToken = new UsernamePasswordAuthenticationToken(
                    loginDTO.getUsername(), loginDTO.getPassword(), new ArrayList<>());
            Authentication auth = authenticationManager.authenticate(authToken);

            return auth;
        } catch (IOException e) {
            throw new RuntimeException("Falha ao autenticar o usuário", e);
        }
    }
    @Override
    protected void successfulAuthentication(HttpServletRequest request, HttpServletResponse response,
                                            FilterChain chain, Authentication authResult) throws IOException, ServletException {

        UserDetails userDetails = (UserDetails) authResult.getPrincipal();
        String username = userDetails.getUsername(); // Isso é o email

        // 1. GERA O TOKEN
        // Agora passamos a role dentro dos claims para o token ficar completo
        String role = userDetails.getAuthorities().stream()
                .map(item -> item.getAuthority())
                .findFirst()
                .orElse("");

        Map<String, Object> claims = new HashMap<>();
        claims.put("role", role);

        String token = jwtUtil.generateToken(username);

        Object entityFound = null;
        Long entityId = null;



        // Fallback: Busca o usuário e verifica nas três tabelas (Customer, Employee, Influencer)
        // para encontrar o ID da tabela de origem onde id_usuario seja igual ao ID do usuário
        if (entityFound == null && entityId == null) {
            Optional<Users> userOpt = usersRepository.findByEmail(username);
            if (userOpt.isPresent()) {
                Users user = userOpt.get();
                Long userId = user.getId();
                
                // Busca eficiente nas três tabelas usando métodos diretos do repositório
                // 1. Busca na tabela Customer
                Optional<Customer> customerOpt = customerRepository.findByUsers_Id(userId);
                if (customerOpt.isPresent()) {
                    Customer customer = customerOpt.get();
                    entityId = customer.getId(); // ID da tabela Customer
                    UsersResponseDTO usersResponseDTO = new UsersResponseDTO(customer.getUsers());
                    CustomerResponseLoginDTO customerDTO = new CustomerResponseLoginDTO(customer, usersResponseDTO);
                    entityFound = customerDTO;
                }
                // 2. Se não encontrou Customer, busca na tabela Employee
                else {
                    Optional<Employee> employeeOpt = employeeRepository.findByUsers_Id(userId);
                    if (employeeOpt.isPresent()) {
                        Employee employee = employeeOpt.get();
                        entityId = employee.getId(); // ID da tabela Employee
                        UsersResponseDTO usersResponseDTO = new UsersResponseDTO(employee.getUsers());
                        EmployeeResponseLoginDTO employeeDTO = new EmployeeResponseLoginDTO(employee, usersResponseDTO);
                        entityFound = employeeDTO;
                    }
                    // 3. Se não encontrou Employee, busca na tabela Influencer
                    else {
                        Optional<Influencer> influencerOpt = influencerRepository.findByUsers_Id(userId);
                        if (influencerOpt.isPresent()) {
                            Influencer influencer = influencerOpt.get();
                            entityId = influencer.getId(); // ID da tabela Influencer
                            UsersResponseDTO usersResponseDTO = new UsersResponseDTO(influencer.getUsers());
                            InfluencerResponseLoginDTO influencerDTO = new InfluencerResponseLoginDTO(influencer, usersResponseDTO);
                            entityFound = influencerDTO;
                        }
                        // 4. Se não encontrou em nenhuma das três tabelas, retorna apenas o Users
                        else {
                            entityId = user.getId(); // ID da tabela Users
                            entityFound = new UsersResponseDTO(user);
                        }
                    }
                }
            }
        }

        // 3. PREPARA O JSON DE RESPOSTA
        response.addHeader("Authorization", "Bearer " + token);
        response.addHeader("Access-Control-Expose-Headers", "Authorization");
        response.setContentType("application/json");
        response.setCharacterEncoding("UTF-8");

        Map<String, Object> responseBody = new HashMap<>();
        responseBody.put("token", token);
        responseBody.put("role", role);

        // O Jackson (ObjectMapper) vai se virar para converter se for Customer, Employee ou Users
        responseBody.put("user", entityFound);

        // 4. CONVERTE E ENVIA
        ObjectMapper objectMapper = new ObjectMapper();

        // === A SOLUÇÃO MÁGICA É ESTA LINHA AQUI ===
        objectMapper.registerModule(new com.fasterxml.jackson.datatype.jsr310.JavaTimeModule());

        // Opcional: Para garantir que saia como "2023-12-10" e não como array [2023,12,10]
        objectMapper.disable(com.fasterxml.jackson.databind.SerializationFeature.WRITE_DATES_AS_TIMESTAMPS);

        response.getWriter().write(objectMapper.writeValueAsString(responseBody));
        response.getWriter().flush();
    }
    @Override
    protected void unsuccessfulAuthentication(HttpServletRequest request,
                                              HttpServletResponse response,
                                              AuthenticationException failed) throws IOException, ServletException {
        // 1. Define o status como 401 (Não Autorizado) em vez de 403
        response.setStatus(HttpServletResponse.SC_UNAUTHORIZED);

        // 2. Define o tipo de conteúdo
        response.setContentType("application/json");
        response.setCharacterEncoding("UTF-8");

        // 3. Escreve a mensagem de erro JSON
        // Dica: Não diga se foi o email ou a senha que errou (segurança), diga "Credenciais inválidas"
        response.getWriter().write(
                "{\n" +
                        "  \"status\": 401,\n" +
                        "  \"error\": \"Unauthorized\",\n" +
                        "  \"message\": \"Email ou senha inválidos\"\n" +
                        "}"
        );
    }
}