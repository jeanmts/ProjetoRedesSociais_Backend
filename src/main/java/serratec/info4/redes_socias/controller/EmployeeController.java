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
import serratec.info4.redes_socias.dto.*;
import serratec.info4.redes_socias.service.EmployeeService;

import java.net.URI;
import java.util.List;

@Tag(name = "Funcionarios", description = "Endpoints para gerenciamento de funcionarios!")
@RestController
@RequestMapping("/employee")
public class EmployeeController {

    @Autowired
    private EmployeeService employeeService;

    @Operation(summary = "Lista todos os funcionarios!")
    @ApiResponses(value = {
            @ApiResponse(responseCode = "200", description = "Lista de clientes retornada com sucesso"),
            @ApiResponse(responseCode = "500", description = "Erro interno no servidor")
    })
    @GetMapping
    public ResponseEntity<List<EmployeeResponseDTO>> getAll() {
        return employeeService.getAllEmployee();
    }
    @Operation(summary = "Busca funcionario pelo ID!")
    @ApiResponses(value = {
            @ApiResponse(responseCode = "200", description = "Cliente retornado com sucesso"),
            @ApiResponse(responseCode = "404", description = "Cliente não encontrado!"),
            @ApiResponse(responseCode = "500", description = "Erro interno no servidor")
    })
    @GetMapping("/{id}")
    public ResponseEntity<EmployeeResponseDTO> getCustomer(@PathVariable Long id) {
        return employeeService.getEmployee(id);
    }

    @Operation(summary = "Cadastra um novo funcionario!")
    @ApiResponses(value = {
            @ApiResponse(responseCode = "201", description = "Cliente cadastrado com sucesso"),
            @ApiResponse(responseCode = "401", description = "Não autorizado!"),
            @ApiResponse(responseCode = "500", description = "Erro interno no servidor")
    })
    @PostMapping
    public ResponseEntity<EmployeeResponseDTO> saveCustomer(@Valid @RequestBody EmployeeRequestDTO employeeRequestDTO) {

        EmployeeResponseDTO employeeResponseDTO = employeeService.registerEmployee(employeeRequestDTO);
        URI uri = ServletUriComponentsBuilder
                .fromCurrentRequest()
                .path("/{id}")
                .buildAndExpand(employeeResponseDTO.getId())
                .toUri();

        return ResponseEntity.created(uri).body(employeeResponseDTO);
    }
    @Operation(summary = "Atualiza um funcionario pelo ID!")
    @ApiResponses(value = {
            @ApiResponse(responseCode = "200", description = "Funcionario atualizado com sucesso"),
            @ApiResponse(responseCode = "404", description = "Não encontrado!"),
            @ApiResponse(responseCode = "500", description = "Erro interno no servidor")
    })
    @PutMapping("/{id}")
    public ResponseEntity<EmployeeUpdateDTO> updateCustomer(@Valid @RequestBody EmployeeUpdateDTO employeeUpdateDTO, @PathVariable Long id) {
        return employeeService.updateEmployee(employeeUpdateDTO, id);
    }
    @Operation(summary = "Deleta um funcionario pelo ID!")
    @ApiResponses(value = {
            @ApiResponse(responseCode = "200", description = "Funcionario deletado com sucesso"),
            @ApiResponse(responseCode = "404", description = "Não encontrado!"),
            @ApiResponse(responseCode = "500", description = "Erro interno no servidor")
    })
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> removeCustomer(@PathVariable Long id) {
        return employeeService.removeEmployee(id);
    }

}
