package serratec.info4.redes_socias.controller;

import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.responses.ApiResponses;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import serratec.info4.redes_socias.dto.UserProfileRequestDTO;
import serratec.info4.redes_socias.dto.UsersPasswordDTO;
import serratec.info4.redes_socias.dto.UsersResponseDTO;
import serratec.info4.redes_socias.service.UsersService;

import java.util.List;

@RestController
@RequestMapping("/users")
public class UsersController {

    @Autowired
    private UsersService usersService;

    @Operation(summary = "Atualiza a senha de um usuário pelo token!")
    @ApiResponses(value = {
            @ApiResponse(responseCode = "200", description = "Senha atualizada com sucesso"),
            @ApiResponse(responseCode = "404", description = "Não encontrado!"),
            @ApiResponse(responseCode = "500", description = "Erro interno no servidor")
    })
    @PutMapping("/forgot-password/{token}")
    public ResponseEntity<UsersPasswordDTO> updateCustomerPassword(@Valid @RequestBody UsersPasswordDTO usersPasswordDTO, @PathVariable String token) {
        return usersService.updatePasswordEmployee(usersPasswordDTO, token);
    }

    @Operation(summary = "Atualiza o permissão de um usuário pelo id!")
    @ApiResponses(value = {
            @ApiResponse(responseCode = "200", description = "Permissão atualizada com sucesso"),
            @ApiResponse(responseCode = "404", description = "Não encontrado!"),
            @ApiResponse(responseCode = "500", description = "Erro interno no servidor")
    })
    @PutMapping("/profile/{id}")
    public ResponseEntity<UsersResponseDTO> updateProfileUser(@Valid @RequestBody UserProfileRequestDTO userProfileRequestDTO, @PathVariable Long id) {
        return usersService.updateUser(userProfileRequestDTO, id);
    }

    @Operation(summary = "Retorna uma lista com todos os usuários!")
    @ApiResponses(value = {
            @ApiResponse(responseCode = "200", description = "Lista retornada com sucesso"),
            @ApiResponse(responseCode = "422", description = "Não autorizado!"),
            @ApiResponse(responseCode = "500", description = "Erro interno no servidor")
    })
    @GetMapping
    public ResponseEntity<List<UsersResponseDTO>> getAllUsers() {
        return usersService.getAllUsers();
    }
}
