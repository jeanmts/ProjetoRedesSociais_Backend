package serratec.info4.redes_socias.service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.web.multipart.MultipartFile;
import serratec.info4.redes_socias.dto.EngagementRequestDTO;
import serratec.info4.redes_socias.dto.EngagementResponseDTO;
import serratec.info4.redes_socias.entity.Brands;
import serratec.info4.redes_socias.entity.Engagement;
import serratec.info4.redes_socias.entity.Image;
import serratec.info4.redes_socias.entity.Influencer;
import serratec.info4.redes_socias.exception.BrandsNotFoundException;
import serratec.info4.redes_socias.exception.ImageException;
import serratec.info4.redes_socias.exception.InfluencerException;
import serratec.info4.redes_socias.repository.BrandsRepository;
import serratec.info4.redes_socias.repository.EngagementRepository;
import serratec.info4.redes_socias.repository.InfluencerRepository;

import java.io.IOException;
import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

@Service
public class EngagementService {

    @Autowired
    private EngagementRepository engagementRepository;

    @Autowired
    private  ImageService imageService;

    @Autowired
    private InfluencerRepository influencerRepository;

    @Autowired
    private BrandsRepository brandsRepository;

    public List<EngagementResponseDTO> getAllEngagement() {
        List<Engagement> engagementList = engagementRepository.findAll();
        List<EngagementResponseDTO> engagementResponseDTOList = new ArrayList<>();

        for (Engagement engagement: engagementList) {
            engagementResponseDTOList.add(new EngagementResponseDTO(engagement));
        }
        return engagementResponseDTOList;
    }

    public List<EngagementResponseDTO> getAllEngagementInfluencer(Long id) {
        Optional<Influencer> influencerOptional = influencerRepository.findById(id);

        if (!influencerOptional.isPresent()) {
            throw new InfluencerException("Influencer não encontrado");
        }
        Optional<List<Engagement>> optionalEngagements = engagementRepository.findEngagementByInfluencer_Id(id);
        List<EngagementResponseDTO> engagementResponseDTOList = new ArrayList<>();

        for (Engagement engagement : optionalEngagements.get()) {
            engagementResponseDTOList.add(new EngagementResponseDTO(engagement));
        }
        return engagementResponseDTOList;
    }

    @Transactional
    public EngagementResponseDTO registerEngagement(EngagementRequestDTO dto, List<MultipartFile> files) throws IOException {

        Engagement engagement = new Engagement();

        engagement.setVisualizacoes(dto.getVisualizacoes());
        engagement.setInteracoes(dto.getInteracoes());
        engagement.setAtividadesPerfil(dto.getAtividadesPerfil());
        engagement.setVisualizacoesSeguidores(dto.getVisualizacoesSeguidores());
        engagement.setVisualizacoesNaoSeguidores(dto.getVisualizacoesNaoSeguidores());
        engagement.setCurtidas(dto.getCurtidas());
        engagement.setTotalComentarios(dto.getTotalComentarios());
        engagement.setReposts(dto.getReposts());
        engagement.setSalvamentos(dto.getSalvamentos());
        engagement.setCompartilhamentos(dto.getCompartilhamentos());
        engagement.setVisitasPerfil(dto.getVisitasPerfil());
        engagement.setNovosSeguidores(dto.getNovosSeguidores());
        engagement.setInfluencer(dto.getInfluencer());
        engagement.setBrands(dto.getBrands());

        if (dto.getInfluencer() == null || dto.getInfluencer().getId() == null) {
            throw new InfluencerException("O ID do influenciador é obrigatório.");
        }
        if (dto.getBrands() == null || dto.getBrands().getId() == null) {
            throw new InfluencerException("O ID do marca é obrigatório.");
        }

        Influencer influencer = influencerRepository.findById(dto.getInfluencer().getId())
                .orElseThrow(() -> new InfluencerException("Influencer não encontrado"));

        Brands brands = brandsRepository.findById(dto.getBrands().getId())
                .orElseThrow(()-> new BrandsNotFoundException("A marca informada não existe!"));

        engagement.setUrlPublicacao(dto.getUrlPublicacao() != null ? dto.getUrlPublicacao() : new ArrayList<>());
        engagement.setImages(new ArrayList<>());
        engagement.setDataCriacao(LocalDateTime.now());

        if (files != null && !files.isEmpty()) {
            imageService.UploadImage(engagement, files);
        }

         if (engagement.getImages().isEmpty()) { throw new ImageException("Imagem é obrigatória!"); }

        Engagement savedEngagement = engagementRepository.save(engagement);

        return new EngagementResponseDTO(savedEngagement);
    }
}
