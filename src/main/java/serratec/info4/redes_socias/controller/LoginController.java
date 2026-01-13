package serratec.info4.redes_socias.controller;

import io.swagger.v3.oas.annotations.parameters.RequestBody;
import io.swagger.v3.oas.annotations.tags.Tag;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import serratec.info4.redes_socias.dto.LoginDTO;
import serratec.info4.redes_socias.security.JwtUtil;

@Tag(name = "Login", description = "Endpoints para realizar login")
@RestController
@RequestMapping("/login")
public class LoginController {

    @Autowired
    private AuthenticationManager authenticationManager;

    @Autowired
    private JwtUtil tokenService;

    @PostMapping
    public ResponseEntity login(@RequestBody LoginDTO dadosLogin) {
        var usernamePassword = new UsernamePasswordAuthenticationToken(dadosLogin.getUsername(), dadosLogin.getPassword());
        var auth = authenticationManager.authenticate(usernamePassword);

        var token = tokenService.generateToken((String) auth.getPrincipal());

        return ResponseEntity.ok(token);
    }
}
