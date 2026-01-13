package serratec.info4.redes_socias.service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;
import serratec.info4.redes_socias.entity.Users;
import serratec.info4.redes_socias.exception.CustomerNotFoundException;
import serratec.info4.redes_socias.exception.UserNotFoundException;
import serratec.info4.redes_socias.repository.UsersRepository;


import java.util.Optional;

@Service
public class RecoverPasswordService {

    @Autowired
    private final EmailService emailService;

    @Autowired
    private UsersRepository usersRepository;
    public RecoverPasswordService(EmailService emailService) {
        this.emailService = emailService;
    }

    public ResponseEntity<String> recoverPassword(String email, String token) {
        // 1. Busca usuário no banco pelo e-mail
        if (email != null) {
            email = email.replace("\"", "");
        }
        Optional<Users> optionalUsers = usersRepository.findByEmail(email);

        if (!optionalUsers.isPresent()) {
            throw new CustomerNotFoundException("Cliente nao encontrado!");
        }

        // 4. Envia o e-mail
        emailService.enviarEmailRecuperacaoSenha(email, token);

        return ResponseEntity.ok().body("E-mail de redefinição de senha enviado!");
    }

    public ResponseEntity<String> forgotPassword(String email) {
        System.out.println(email);
        if (email != null) {
            email = email.replace("\"", "");
        }
        Optional<Users> optionalUsers = usersRepository.findByEmail(email);

        if (!optionalUsers.isPresent()) {
            throw new UserNotFoundException("Usuário não encontrado ou email invalido!");
        }

        emailService.forgotPassword(email);

        return ResponseEntity.ok().body("Email de recuperação enviado!");
    }
}
