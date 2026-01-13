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
import serratec.info4.redes_socias.service.InfluencerService;

import java.net.URI;
import java.util.List;

@Tag(name = "Influencer", description = "Endpoint de  gerenciamento de Influencers!")
@RestController
@RequestMapping("/influencer")
public class InfluencerController {

    @Autowired
    private InfluencerService influencerService;

    @Operation(summary = "Lista todos os influences!")
    @ApiResponses(value = {
            @ApiResponse(responseCode = "200", description = "Lista de influences retornada com sucesso"),
            @ApiResponse(responseCode = "500", description = "Erro interno no servidor")
    })
    @GetMapping
    public ResponseEntity<List<InfluencerResponseDTO>> getAll() {
        return influencerService.getAllInfluencers();
    }

    @Operation(summary = "Busca influences pelo ID!")
    @ApiResponses(value = {
            @ApiResponse(responseCode = "200", description = "Influence retornado com sucesso"),
            @ApiResponse(responseCode = "404", description = "Influence não encontrado!"),
            @ApiResponse(responseCode = "500", description = "Erro interno no servidor")
    })
    @GetMapping("/{id}")
    public ResponseEntity<InfluencerResponseDTO> getInfluencer(@PathVariable Long id) {
        return influencerService.getInfluencers(id);
    }

    @Operation(summary = "Cadastra um novo influencer!")
    @ApiResponses(value = {
            @ApiResponse(responseCode = "201", description = "Influencer cadastrado com sucesso"),
            @ApiResponse(responseCode = "401", description = "Não autorizado!"),
            @ApiResponse(responseCode = "500", description = "Erro interno no servidor")
    })
    @PostMapping("/register")
    public ResponseEntity<InfluencerResponseDTO> saveInfluencer(@Valid @RequestBody InfluencerRequestDTO influencerRequestDTO) {

        InfluencerResponseDTO influencerResponseDTO = influencerService.registerInfluencer(influencerRequestDTO);
        URI uri = ServletUriComponentsBuilder
                .fromCurrentRequest()
                .path("/{id}")
                .buildAndExpand(influencerResponseDTO.getId())
                .toUri();

        return ResponseEntity.created(uri).body(influencerResponseDTO);

    }

    @Operation(summary = "Atualiza um influencer pelo ID!")
    @ApiResponses(value = {
            @ApiResponse(responseCode = "200", description = "Influencer atualizado com sucesso"),
            @ApiResponse(responseCode = "404", description = "Não encontrado!"),
            @ApiResponse(responseCode = "500", description = "Erro interno no servidor")
    })
    @PutMapping("/{id}")
    public ResponseEntity<InfluencerUpdateDTO> updateInfluencer(@Valid @RequestBody InfluencerUpdateDTO influencerUpdateDTO, @PathVariable Long id) {
        return influencerService.updateInfluencer(influencerUpdateDTO, id);
    }
    @Operation(summary = "Deleta um influencer pelo ID!")
    @ApiResponses(value = {
            @ApiResponse(responseCode = "200", description = "Influencer deletado com sucesso"),
            @ApiResponse(responseCode = "404", description = "Não encontrado!"),
            @ApiResponse(responseCode = "500", description = "Erro interno no servidor")
    })
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> removeInfluencer(@PathVariable Long id) {
        return influencerService.deleteInfluencer(id);
    }
}
