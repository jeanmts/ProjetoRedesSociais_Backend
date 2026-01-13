package serratec.info4.redes_socias.controller;

import io.swagger.v3.oas.annotations.tags.Tag;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;
import serratec.info4.redes_socias.dto.EmailDTO;
import serratec.info4.redes_socias.service.EmailService;

@Tag(name = "Email", description = "Endpoints para gerenciamento de email!")
@RestController
@RequestMapping("/email")
public class EmailController {

    @Autowired
    private EmailService emailService;

    @PostMapping("/send")
    public String enviar(@RequestBody EmailDTO emailDto) {
        return emailService.enviarEmail(emailDto);
    }
}