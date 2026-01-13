package serratec.info4.redes_socias.service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.stereotype.Service;
import serratec.info4.redes_socias.entity.Users;
import serratec.info4.redes_socias.repository.UsersRepository;

import java.util.Optional;


@Service
public class AuthService implements UserDetailsService {

    @Autowired
    private UsersRepository usersRepository;

    @Override
    public UserDetails loadUserByUsername(String email) throws UsernameNotFoundException {

        Optional<Users> users = usersRepository.findByEmail(email);
        if (users.isPresent()) {
            return users.get();
        }

        throw new UsernameNotFoundException("Usuário não encontrado: " + email);
    }
}