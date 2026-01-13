package serratec.info4.redes_socias.controller;


import org.springframework.http.HttpStatus;
import org.springframework.http.HttpStatusCode;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;
import serratec.info4.redes_socias.dto.EngagementRequestDTO;
import serratec.info4.redes_socias.dto.EngagementResponseDTO;
import serratec.info4.redes_socias.service.EngagementService;

import java.io.IOException;
import java.util.List;

@RestController
@RequestMapping("/engagement")
public class EngagementController {

    private EngagementService engagementService;

    public EngagementController (EngagementService engagementService) {
        this.engagementService = engagementService;
    }

    @GetMapping
    public ResponseEntity<List<EngagementResponseDTO>> getAllEngagement(){
        return ResponseEntity.ok().body(engagementService.getAllEngagement());
    }

    @GetMapping("/{id}")
    public ResponseEntity<List<EngagementResponseDTO>> getAllEngagementInfluencer(@PathVariable Long id){
        return ResponseEntity.ok().body(engagementService.getAllEngagementInfluencer(id));
    }

    @PostMapping
    public ResponseEntity<EngagementResponseDTO> create(
            @RequestPart("data") EngagementRequestDTO dto,
            @RequestPart(value = "file", required = false) List<MultipartFile> files) throws  IOException {

        EngagementResponseDTO responseDTO = engagementService.registerEngagement(dto, files);

        return ResponseEntity.status(HttpStatus.CREATED).body(responseDTO);
    }
}
