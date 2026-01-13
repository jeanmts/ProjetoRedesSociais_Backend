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
import serratec.info4.redes_socias.dto.BrandsRequestDTO;
import serratec.info4.redes_socias.dto.BrandsResponseDTO;
import serratec.info4.redes_socias.dto.BrandsStatusDTO;
import serratec.info4.redes_socias.service.BrandsService;

import java.net.URI;
import java.util.List;

@Tag(name = "Marcas", description = "Endpoints para gerenciamento de marcas!")
@RestController
@RequestMapping("/brands")
public class BrandsController {

    @Autowired
    private BrandsService brandsService;

    @Operation(summary = "Lista todos as marcas!")
    @ApiResponses(value = {
            @ApiResponse(responseCode = "200", description = "Lista de marcas retornada com sucesso"),
            @ApiResponse(responseCode = "500", description = "Erro interno no servidor")
    })
    @GetMapping
    public ResponseEntity<List<BrandsResponseDTO>> getAll() {
        return brandsService.getAllBrands();
    }

    @Operation(summary = "Lista todas as marcas de um cliente!")
    @ApiResponses(value = {
            @ApiResponse(responseCode = "200", description = "Lista de marcas retornada com sucesso"),
            @ApiResponse(responseCode = "422",description = "Nenhuma marca foi encontrada para esse cliente!"),
            @ApiResponse(responseCode = "500", description = "Erro interno no servidor")
    })
    @GetMapping("/customer/{id}")
    public ResponseEntity<List<BrandsResponseDTO>> getBrandsCustomer(@Valid @PathVariable Long id) {
        return brandsService.getAllBrandsCustomer(id);
    }

    @Operation(summary = "Lista todas as marcas vinculadas a um influencer!")
    @ApiResponses(value = {
            @ApiResponse(responseCode = "200", description = "Lista de marcas retornada com sucesso"),
            @ApiResponse(responseCode = "422",description = "Nenhuma marca foi encontrada para esse influencer!"),
            @ApiResponse(responseCode = "500", description = "Erro interno no servidor")
    })
    @GetMapping("/influencer/{id}")
    public ResponseEntity<List<BrandsResponseDTO>> getBrandsInfluencer(@Valid @PathVariable Long id) {
        return brandsService.getAllBrandsInfluencer(id);
    }

    @Operation(summary = "Retorna uma marca pelo seu id!")
    @ApiResponses(value = {
            @ApiResponse(responseCode = "200", description = "Marca retornada com sucesso"),
            @ApiResponse(responseCode = "422", description = "A marca informada não foi encontrada"),
            @ApiResponse(responseCode = "500", description = "Erro interno no servidor")
    })
    @GetMapping("/{id}")
    public ResponseEntity<BrandsResponseDTO> getBrands(@PathVariable Long id) {
        return brandsService.getBrands(id);
    }

    @Operation(summary = "Cadastra uma nova marca!")
    @ApiResponses(value = {
            @ApiResponse(responseCode = "201", description = "Marca cadastrada com sucesso"),
            @ApiResponse(responseCode = "422", description = "A marca informada não foi encontrada"),
            @ApiResponse(responseCode = "500", description = "Erro interno no servidor")
    })
    @PostMapping
    public ResponseEntity<BrandsResponseDTO> registerBrands(@Valid @RequestBody BrandsRequestDTO brandsRequestDTO) {
        BrandsResponseDTO brandsResponseDTO = brandsService.registerBrands(brandsRequestDTO);

        URI uri = ServletUriComponentsBuilder
                .fromCurrentRequest()
                .path("/{id}")
                .buildAndExpand(brandsResponseDTO.getId())
                .toUri();

        return ResponseEntity.created(uri).body(brandsResponseDTO);
    }

    @Operation(summary = "Atualiza uma marca pelo seu id!")
    @ApiResponses(value = {
            @ApiResponse(responseCode = "200", description = "Marca atualizada com sucesso"),
            @ApiResponse(responseCode = "422", description = "A marca informada não foi encontrada"),
            @ApiResponse(responseCode = "500", description = "Erro interno no servidor")
    })
    @PutMapping("/{id}")
    public ResponseEntity<BrandsResponseDTO> updateBrands(@Valid @RequestBody BrandsRequestDTO brandsRequestDTO, @PathVariable  Long id) {
        return brandsService.updateBrands(brandsRequestDTO, id);
    }

    @Operation(summary = "Atualiza o status de uma marca pelo seu id!")
    @ApiResponses(value = {
            @ApiResponse(responseCode = "200", description = "Status atualizado com sucesso"),
            @ApiResponse(responseCode = "422", description = "A marca informada não foi encontrada"),
            @ApiResponse(responseCode = "500", description = "Erro interno no servidor")
    })
    @PutMapping("/employee/{id}")
    public ResponseEntity<BrandsResponseDTO> updateStatusBrands(@Valid @RequestBody BrandsStatusDTO brandsStatusDTO, @PathVariable Long id){
        return brandsService.updateStatusBrands(brandsStatusDTO, id);

    }

    @Operation(summary = "Deleta uma marca pelo seu id!")
    @ApiResponses(value = {
            @ApiResponse(responseCode = "200", description = "Marca deletada com sucesso"),
            @ApiResponse(responseCode = "422", description = "A marca informada não foi encontrada"),
            @ApiResponse(responseCode = "500", description = "Erro interno no servidor")
    })
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteBrands(@PathVariable Long id) {
        return brandsService.deleteBrands(id);
    }
}
