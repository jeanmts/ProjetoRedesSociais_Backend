package serratec.info4.redes_socias.controller;

import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.responses.ApiResponses;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.servlet.support.ServletUriComponentsBuilder;
import serratec.info4.redes_socias.dto.CustomerUpdateDTO;
import serratec.info4.redes_socias.dto.UsersPasswordDTO;
import serratec.info4.redes_socias.dto.CustomerRequestDTO;
import serratec.info4.redes_socias.dto.CustomerResponseDTO;
import serratec.info4.redes_socias.service.CustomerService;

import java.net.URI;
import java.util.List;

@Tag(name = "Clientes", description = "Endpoints para gerenciamento de clientes!")
@RestController
@RequestMapping("/customers")
public class CustomerController {

    @Autowired
    private CustomerService customerService;

    @Operation(summary = "Lista todos os clientes!")
    @ApiResponses(value = {
            @ApiResponse(responseCode = "200", description = "Lista de clientes retornada com sucesso"),
            @ApiResponse(responseCode = "500", description = "Erro interno no servidor")
    })
    @GetMapping
    public ResponseEntity<List<CustomerResponseDTO>> getAll() {
        return customerService.getAllCustomer();
    }

    @Operation(summary = "Busca cliente pelo ID!")
    @ApiResponses(value = {
            @ApiResponse(responseCode = "200", description = "Cliente retornado com sucesso"),
            @ApiResponse(responseCode = "404", description = "Cliente não encontrado!"),
            @ApiResponse(responseCode = "500", description = "Erro interno no servidor")
    })
    @GetMapping("/{id}")
    public ResponseEntity<CustomerResponseDTO> getCustomer(@PathVariable Long id) {
        return customerService.getCustomer(id);
    }

    @Operation(summary = "Cadastra um novo cliente!")
    @ApiResponses(value = {
            @ApiResponse(responseCode = "201", description = "Cliente cadastrado com sucesso"),
            @ApiResponse(responseCode = "401", description = "Não autorizado!"),
            @ApiResponse(responseCode = "500", description = "Erro interno no servidor")
    })
    @PostMapping
    public ResponseEntity<CustomerResponseDTO> saveCustomer(@Valid @RequestBody CustomerRequestDTO customerRequestDTO) {

        CustomerResponseDTO customerResponseDTO = customerService.registerCustomer(customerRequestDTO);
        URI uri = ServletUriComponentsBuilder
                .fromCurrentRequest()
                .path("/{id}")
                .buildAndExpand(customerResponseDTO.getId())
                .toUri();

        return ResponseEntity.created(uri).body(customerResponseDTO);

    }

    @Operation(summary = "Atualiza um cliente pelo ID!")
    @ApiResponses(value = {
            @ApiResponse(responseCode = "200", description = "Cliente atualizado com sucesso"),
            @ApiResponse(responseCode = "404", description = "Não encontrado!"),
            @ApiResponse(responseCode = "500", description = "Erro interno no servidor")
    })
    @PutMapping("/{id}")
    public ResponseEntity<CustomerUpdateDTO> updateCustomer(@Valid @RequestBody CustomerUpdateDTO customerRequestDTO, @PathVariable Long id) {
        return customerService.updateCustomer(customerRequestDTO, id);
    }
    @Operation(summary = "Deleta um cliente pelo ID!")
    @ApiResponses(value = {
            @ApiResponse(responseCode = "200", description = "Cliente deletado com sucesso"),
            @ApiResponse(responseCode = "404", description = "Não encontrado!"),
            @ApiResponse(responseCode = "500", description = "Erro interno no servidor")
    })
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> removeCustomer(@PathVariable Long id) {
        return customerService.removeCustomer(id);
    }


}
