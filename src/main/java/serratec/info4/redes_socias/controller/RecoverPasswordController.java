package serratec.info4.redes_socias.controller;

import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.responses.ApiResponses;
import io.swagger.v3.oas.annotations.tags.Tag;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import serratec.info4.redes_socias.service.RecoverPasswordService;

@Tag(name = "Recuperação/Redefinição de senhas", description = "Endpoints para gerenciamento de recuperação/redefinição de senhas!")
@RestController
@RequestMapping("/recover")
public class RecoverPasswordController {

    @Autowired
    private RecoverPasswordService recoverPasswordService;

    @Operation(summary = "Redefine a senha link recebido pelo email!")
    @ApiResponses(value = {
            @ApiResponse(responseCode = "201", description = "Senha atualizada com sucesso"),
            @ApiResponse(responseCode = "401", description = "Não autorizado!"),
            @ApiResponse(responseCode = "500", description = "Erro interno no servidor")
    })

    @PutMapping("/password/{token}")
    public ResponseEntity<String> recoverPassword(@RequestBody String email, @PathVariable String token) {
        return recoverPasswordService.recoverPassword(email, token);
    }

    @Operation(summary = "Recupera a senha pelo email!")
    @ApiResponses(value = {
            @ApiResponse(responseCode = "201", description = "Senha atualizada com sucesso"),
            @ApiResponse(responseCode = "401", description = "Não autorizado!"),
            @ApiResponse(responseCode = "500", description = "Erro interno no servidor")
    })
    @PutMapping("/forgot")
    public ResponseEntity<String> forgotPassword(@RequestBody String email){
        return recoverPasswordService.forgotPassword(email);
    }
}
