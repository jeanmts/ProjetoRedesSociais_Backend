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
import serratec.info4.redes_socias.entity.Metrics;
import serratec.info4.redes_socias.service.MetricsService;

import java.net.URI;
import java.util.List;

@Tag(name = "Metricas", description = "Endpoints para gerenciamento de metricas!")
@RestController
@RequestMapping("/metrics")
public class MetricsController {

    @Autowired
    private MetricsService metricsService;

    @Operation(summary = "Lista todos os metricas!")
    @ApiResponses(value = {
            @ApiResponse(responseCode = "200", description = "Lista de metricas retornada com sucesso"),
            @ApiResponse(responseCode = "500", description = "Erro interno no servidor")
    })
    @GetMapping
    public ResponseEntity<List<MetricsResponseDTO>> getAllMetrics() {
        return metricsService.getAllInMetrics();
    }

    @Operation(summary = "Busca metrica pelo ID!")
    @ApiResponses(value = {
            @ApiResponse(responseCode = "200", description = "Metrica retornado com sucesso"),
            @ApiResponse(responseCode = "404", description = "Metrica não encontrado!"),
            @ApiResponse(responseCode = "500", description = "Erro interno no servidor")
    })
    @GetMapping("/{id}")
    public ResponseEntity<MetricsResponseDTO> getMetrics(@PathVariable Long id) {
        return metricsService.getMetrics(id);
    }

    @Operation(summary = "Busca todas as metricas de um influencer pelo seu ID!")
    @ApiResponses(value = {
            @ApiResponse(responseCode = "200", description = "<Metricas retornado com sucesso"),
            @ApiResponse(responseCode = "404", description = "Influence não encontrado!"),
            @ApiResponse(responseCode = "500", description = "Erro interno no servidor")
    })
    @GetMapping("/influencer/{id}")
    public ResponseEntity<List<Metrics>> getAllMetricsForInfluencer(@PathVariable Long id) {
        return ResponseEntity.ok().body(metricsService.getAllMetricsForInfluencer(id));
    }

    @Operation(summary = "Cadastra um nova metrica!")
    @ApiResponses(value = {
            @ApiResponse(responseCode = "201", description = "Metrica cadastrada com sucesso"),
            @ApiResponse(responseCode = "401", description = "Não autorizado!"),
            @ApiResponse(responseCode = "500", description = "Erro interno no servidor")
    })

    @PostMapping
    public ResponseEntity<MetricsResponseDTO> saveMetrics(@Valid @RequestBody MetricsRequestDTO metricsRequestDTO) {

        MetricsResponseDTO metricsResponseDTO = metricsService.registerMetrics(metricsRequestDTO);
        URI uri = ServletUriComponentsBuilder
                .fromCurrentRequest()
                .path("/{id}")
                .buildAndExpand(metricsResponseDTO.getId())
                .toUri();

        return ResponseEntity.created(uri).body(metricsResponseDTO);

    }

    @Operation(summary = "Atualiza um métrica pelo ID!")
    @ApiResponses(value = {
            @ApiResponse(responseCode = "200", description = "Influencer atualizado com sucesso"),
            @ApiResponse(responseCode = "404", description = "Não encontrado!"),
            @ApiResponse(responseCode = "500", description = "Erro interno no servidor")
    })
    @PutMapping("/{id}")
    public ResponseEntity<MetricsResponseDTO> updateMetric(@Valid @RequestBody MetricsRequestDTO metricsRequestDTO, @PathVariable Long id) {
        return metricsService.updateMetrics(metricsRequestDTO, id);
    }
    @Operation(summary = "Deleta uma metrica pelo ID!")
    @ApiResponses(value = {
            @ApiResponse(responseCode = "200", description = "Metrica deletada com sucesso"),
            @ApiResponse(responseCode = "404", description = "Não encontrado!"),
            @ApiResponse(responseCode = "500", description = "Erro interno no servidor")
    })
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> removeCustomer(@PathVariable Long id) {
        return metricsService.deleteMetrics(id);
    }

}
