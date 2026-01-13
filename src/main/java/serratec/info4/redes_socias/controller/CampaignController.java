package serratec.info4.redes_socias.controller;

import jakarta.validation.Valid;
import serratec.info4.redes_socias.dto.CampaignRequestDTO;
import serratec.info4.redes_socias.dto.CampaignResponseDTO;
import serratec.info4.redes_socias.dto.CampaignStatusRequestDTO;
import serratec.info4.redes_socias.dto.CampaignUpdateRequestDTO;
import serratec.info4.redes_socias.dto.FileDownloadResponseDTO;
import serratec.info4.redes_socias.entity.Campaign;
import serratec.info4.redes_socias.service.CampaignService;

import jakarta.servlet.http.HttpServletRequest;

import org.springframework.http.HttpHeaders;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;

import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;

import com.fasterxml.jackson.databind.ObjectMapper;

import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.responses.ApiResponses;
import io.swagger.v3.oas.annotations.tags.Tag;

import java.util.List;
import java.util.Optional;

@Tag(name = "Campanhas", description = "Endpoints para gerenciamento de campanhas!")
@RestController
@RequestMapping("/campaigns")
public class CampaignController {

	private final CampaignService service;
	private final ObjectMapper mapper = new ObjectMapper();

	public CampaignController(CampaignService service) {
		this.service = service;
	}

	@Operation(summary = "Cadastra uma nova campanha!")
	@ApiResponses(value = {
            @ApiResponse(responseCode = "201", description = "Campanha cadastrada com sucesso"),
            @ApiResponse(responseCode = "401", description = "Não autorizado!"),
            @ApiResponse(responseCode = "500", description = "Erro interno no servidor")
    })
	@PostMapping(value = "/{brandId}", consumes = { "multipart/form-data" })
	public ResponseEntity<?> saveCampaign(@PathVariable Long brandId, @RequestPart("data") String json,
			@RequestPart(value = "file", required = false) MultipartFile file, HttpServletRequest servletRequest)
			throws Exception {

		CampaignRequestDTO req = mapper.readValue(json, CampaignRequestDTO.class);

		String username = servletRequest.getUserPrincipal() != null ? servletRequest.getUserPrincipal().getName()
				: "system";

		Campaign c = service.create(brandId, req, file, username);
		return ResponseEntity.status(201).body(java.util.Map.of("id", c.getId()));
	}

    @Operation(summary = "Atualiza campanha pelo id da marca e da campanha!")
    @ApiResponses(value = {
            @ApiResponse(responseCode = "200", description = "Campanha atualizada com sucesso"),
            @ApiResponse(responseCode = "404", description = "Não encontrado!"),
            @ApiResponse(responseCode = "500", description = "Erro interno no servidor")
    })
	@PutMapping(value = "/{brandId}/{campaignId}", consumes = { "multipart/form-data" })
	public ResponseEntity<?> update(@PathVariable Long brandId, @PathVariable Long campaignId,
			@RequestPart("data") String json, @RequestPart(value = "file", required = false) MultipartFile file,
			HttpServletRequest servletRequest) throws Exception {

		CampaignUpdateRequestDTO req = mapper.readValue(json, CampaignUpdateRequestDTO.class);

		String username = servletRequest.getUserPrincipal() != null ? servletRequest.getUserPrincipal().getName()
				: "system";

		Campaign updated = service.update(brandId, campaignId, req, file, username);
		return ResponseEntity.ok(java.util.Map.of("id", updated.getId()));
	}

    @Operation(summary = "Download do arquivo da campanha!")
    @ApiResponses(value = {
            @ApiResponse(responseCode = "200", description = "Download realizado com sucesso"),
            @ApiResponse(responseCode = "404", description = "Não encontrado!"),
            @ApiResponse(responseCode = "500", description = "Erro interno no servidor")
    })
	@GetMapping("/{brandId}/{campaignId}/file")
	public ResponseEntity<?> downloadPresentation(@PathVariable Long brandId, @PathVariable Long campaignId) {
		FileDownloadResponseDTO file = service.downloadPresentation(campaignId);

		return ResponseEntity.ok()
				.header(HttpHeaders.CONTENT_DISPOSITION, "attachment; filename=\"" + file.getFileName() + "\"")
				.contentType(MediaType.parseMediaType(file.getContentType())).body(file.getFileData());
	}

    @Operation(summary = "Lista campanhas por marcas!")
    @ApiResponses(value = {
            @ApiResponse(responseCode = "200", description = "Lista de campanhas por marcas retornada com sucesso"),
            @ApiResponse(responseCode = "500", description = "Erro interno no servidor")
    })
	@GetMapping("/{brandId}")
	public ResponseEntity<List<CampaignResponseDTO>> listAllCampaignForBrands(@PathVariable Long brandId) {
		return service.getAllCampaignForBrands(brandId);
	}

    @Operation(summary = "Lista campanhas por Cliente!")
    @ApiResponses(value = {
            @ApiResponse(responseCode = "200", description = "Lista de campanhas retornada com sucesso"),
            @ApiResponse(responseCode = "500", description = "Erro interno no servidor")
    })
    @GetMapping("/customer/{customerId}")
    public ResponseEntity<List<CampaignResponseDTO>> listAllCampaignForCustomer(@PathVariable Long customerId) {
        return service.getAllCampaignForCustomer(customerId);
    }

    @Operation(summary = "Lista campanhas por Influencer!")
    @ApiResponses(value = {
            @ApiResponse(responseCode = "200", description = "Lista de campanhas retornada com sucesso"),
            @ApiResponse(responseCode = "500", description = "Erro interno no servidor")
    })
    @GetMapping("/influencer/{influencerId}")
    public ResponseEntity<List<CampaignResponseDTO>> listAllCampaignForInfluencer(@PathVariable Long influencerId) {
        return service.getAllCampaignForInfluencer(influencerId);
    }

    @Operation(summary = "Lista todas as camapanhas!")
    @ApiResponses(value = {
            @ApiResponse(responseCode = "200", description = "Lista de campanhas retornada com sucesso"),
            @ApiResponse(responseCode = "500", description = "Erro interno no servidor")
    })
	@GetMapping
	public ResponseEntity<List<CampaignResponseDTO>> listAllCampaign() {
		return service.getAllCampaign();
	}

    @Operation(summary = "Atualiza o status da campanha!")
    @ApiResponses(value = {
            @ApiResponse(responseCode = "200", description = "Status atualizado com sucesso"),
            @ApiResponse(responseCode = "404", description = "Não encontrado!"),
            @ApiResponse(responseCode = "500", description = "Erro interno no servidor")
    })
	public ResponseEntity<?> updateStatus(@PathVariable Long brandId, @PathVariable Long campaignId,
			@RequestBody CampaignStatusRequestDTO request, HttpServletRequest servletRequest) {

		String username = servletRequest.getUserPrincipal() != null ? servletRequest.getUserPrincipal().getName()
				: "system";

		Campaign updated = service.updateStatus(brandId, campaignId, request.getStatus(), username);

		return ResponseEntity.ok(java.util.Map.of("id", updated.getId(), "ativo", updated.getStatus()));
	}

    @Operation(summary = "Atualiza o status da campanha!")
    @ApiResponses(value = {
            @ApiResponse(responseCode = "200", description = "Status atualizado com sucesso"),
            @ApiResponse(responseCode = "404", description = "Não encontrado!"),
            @ApiResponse(responseCode = "500", description = "Erro interno no servidor")
    })
    @PutMapping("/update/{campaignId}")
    public ResponseEntity<CampaignResponseDTO> updateStatusCampaign(@Valid @RequestBody CampaignStatusRequestDTO campaignStatusRequestDTO, @PathVariable Long campaignId) {
        return ResponseEntity.ok().body(service.updateStatusCampaign(campaignId, campaignStatusRequestDTO ));
    }

}
