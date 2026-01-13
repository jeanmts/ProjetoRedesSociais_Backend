package serratec.info4.redes_socias.config;

import java.util.Arrays;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.http.HttpMethod;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.config.annotation.authentication.configuration.AuthenticationConfiguration;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.config.annotation.web.configuration.EnableWebSecurity;
import org.springframework.security.config.http.SessionCreationPolicy;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.security.web.SecurityFilterChain;
import org.springframework.security.web.authentication.UsernamePasswordAuthenticationFilter;
import org.springframework.web.cors.CorsConfiguration;
import org.springframework.web.cors.CorsConfigurationSource;
import org.springframework.web.cors.UrlBasedCorsConfigurationSource;
import serratec.info4.redes_socias.repository.CustomerRepository;
import serratec.info4.redes_socias.repository.EmployeeRepository;
import serratec.info4.redes_socias.repository.InfluencerRepository;
import serratec.info4.redes_socias.repository.UsersRepository;
import serratec.info4.redes_socias.security.JwtAuthenticationFilter;
import serratec.info4.redes_socias.security.JwtAuthorizationFilter;
import serratec.info4.redes_socias.security.JwtUtil;


@Configuration
@EnableWebSecurity
public class ConfigSeguranca {

    @Autowired
    private JwtUtil jwtUtil;

    @Autowired
    private UserDetailsService userDetailsService;

    @Bean
    public SecurityFilterChain filterChain(HttpSecurity http, UsersRepository usersRepository,
                                           CustomerRepository customerRepository,
                                           EmployeeRepository employeeRepository,
                                           InfluencerRepository influencerRepository ) throws Exception {

        // Recupera o manager uma vez para não repetir código
        AuthenticationManager authManager = authenticationManager(
                http.getSharedObject(AuthenticationConfiguration.class));

        http
                .csrf(csrf -> csrf.disable())
                .cors(cors -> cors.configurationSource(corsConfigurationSource()))
                .sessionManagement(session -> session.sessionCreationPolicy(SessionCreationPolicy.STATELESS))
                .authorizeHttpRequests(auth -> auth
                        // 1. Endpoints Públicos
                        .requestMatchers("/", "/public/**", "/login").permitAll()
                        .requestMatchers("/swagger-ui/**", "/v3/api-docs/**").permitAll()
                        .requestMatchers(HttpMethod.PUT, "/recover/forgot/**").permitAll()
                        .requestMatchers(HttpMethod.PUT, "/users/forgot-password/**").permitAll()


                        // 2. Regras de Brands (Marcas)
                        // Aqui dizemos: Cliente OU Admin podem acessar
                        .requestMatchers(HttpMethod.PUT, "/brands/**").hasAnyRole("CLIENTE", "ADMIN")
                        .requestMatchers(HttpMethod.GET, "/brands/customer/**").hasAnyRole("CLIENTE", "ADMIN")
                        .requestMatchers(HttpMethod.POST, "/brands").hasAnyRole("CLIENTE", "ADMIN")
                        .requestMatchers(HttpMethod.GET, "/customers/**").hasAnyRole("CLIENTE", "ADMIN", "INFLUENCER")
                        .requestMatchers(HttpMethod.PUT, "/customers/forgot-password/**").hasAnyRole("CLIENTE", "ADMIN")
                        .requestMatchers(HttpMethod.GET, "/campaigns/customer/**").hasAnyRole("CLIENTE","ADMIN")
                        .requestMatchers(HttpMethod.PUT, "/customers/**").hasAnyRole("CLIENTE", "ADMIN")
                        .requestMatchers(HttpMethod.GET, "/campaigns/influencer/**").hasAnyRole("INFLUENCER","ADMIN")
                        .requestMatchers(HttpMethod.PUT, "/campaigns/update/**").hasRole("ADMIN")


                        // Acessos do influencer

                        .requestMatchers(HttpMethod.PUT,"/influencer/**").hasAnyRole("INFLUENCER", "ADMIN")
                        .requestMatchers(HttpMethod.GET,"/influencer/**").hasAnyRole("INFLUENCER", "ADMIN", "CLIENTE")
                        .requestMatchers(HttpMethod.DELETE,"/influencer/**").hasAnyRole( "ADMIN")
                        .requestMatchers(HttpMethod.GET, "/metrics/**").hasAnyRole("INFLUENCER", "ADMIN")
                        .requestMatchers(HttpMethod.POST, "/metrics").hasAnyRole("INFLUENCER", "ADMIN")
                        .requestMatchers(HttpMethod.PUT,"/influencer/forgot-password/").hasAnyRole("INFLUENCER", "ADMIN")
                        .requestMatchers(HttpMethod.POST,"/engagement/**").hasAnyRole("INFLUENCER","ADMIN")
                        .requestMatchers(HttpMethod.GET, "/engagement/**").hasAnyRole("INFLUENCER", "ADMIN")
                        .requestMatchers(HttpMethod.GET, "/metrics/influencer/**").hasAnyRole("INFLUENCER", "ADMIN")
                        .requestMatchers(HttpMethod.GET, "/metrics/influencer/**").hasAnyRole("INFLUENCER", "ADMIN")
                        .requestMatchers(HttpMethod.GET, "/brands/influencer/**").hasAnyRole("INFLUENCER", "ADMIN")
                        .requestMatchers(HttpMethod.GET,"/campaigns/influencer/**").hasRole("ADMIN")

                        // 3. Outras Regras Específicas
                        .requestMatchers(HttpMethod.PUT, "/customers/**").hasAnyRole("CLIENTE", "ADMIN")

                        // 4. Regras Genéricas (ADMIN tem acesso total ao resto)
                        .requestMatchers("/recover/password/**").hasRole("ADMIN")
                        .requestMatchers("/influencer/**").hasRole("ADMIN")
                        .requestMatchers("/campaigns/**").hasRole("ADMIN")
                        .requestMatchers("/campaigns/customer/**").hasRole("ADMIN")
                        .requestMatchers("/customers/**").hasRole("ADMIN")
                        .requestMatchers("/engagement/**").hasRole("ADMIN")
                        .requestMatchers("/profile/**").hasRole("ADMIN")
                        .requestMatchers("/employee/**").hasRole("ADMIN")
                        .requestMatchers("/metrics/**").hasRole("ADMIN")
                        .requestMatchers("/recover/**").hasRole("ADMIN")
                        .requestMatchers("/brands/**").hasRole("ADMIN")
                        .requestMatchers("/email/**").hasRole("ADMIN")
                        .requestMatchers("/users").hasRole("ADMIN")
                        .anyRequest().authenticated()
                );

        // Adiciona os seus filtros configurados
        http.addFilter(new JwtAuthenticationFilter(
                authManager,
                jwtUtil,
                usersRepository,
                customerRepository,
                employeeRepository,
                influencerRepository
        ));

        http.addFilterBefore(
                new JwtAuthorizationFilter(authManager, jwtUtil, userDetailsService),
                UsernamePasswordAuthenticationFilter.class
        );

        return http.build();
    }

    @Bean
    public CorsConfigurationSource corsConfigurationSource() {
        CorsConfiguration configuration = new CorsConfiguration();
        configuration.setAllowedOrigins(Arrays.asList("http://localhost:3000", "http://localhost:5173", "http://35.238.72.79:8005", "http://localhost:3000", "*"));
        configuration.setAllowedMethods(Arrays.asList("GET","POST","PUT","DELETE","OPTIONS", "HEAD"));
        UrlBasedCorsConfigurationSource source = new UrlBasedCorsConfigurationSource();
        source.registerCorsConfiguration("/**", configuration.applyPermitDefaultValues());
        return source;
    }

    @Bean
    public AuthenticationManager authenticationManager
            (AuthenticationConfiguration authenticationConfiguration) throws Exception {
        return authenticationConfiguration.getAuthenticationManager();
    }

    @Bean
    public BCryptPasswordEncoder bCryptPasswordEncoder() {
        return new BCryptPasswordEncoder();
    }

}