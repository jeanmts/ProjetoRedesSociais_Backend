package serratec.info4.redes_socias.service;

import org.springframework.http.ResponseEntity;
import org.springframework.transaction.annotation.Transactional;
import serratec.info4.redes_socias.dto.*;
import serratec.info4.redes_socias.entity.Brands;
import serratec.info4.redes_socias.entity.Campaign;
import serratec.info4.redes_socias.enums.StatusCampaing;
import serratec.info4.redes_socias.exception.CampaignNotFoundException;
import serratec.info4.redes_socias.exception.NotFoundException;
import serratec.info4.redes_socias.exception.ValidationException;
import serratec.info4.redes_socias.repository.BrandsRepository;
import serratec.info4.redes_socias.repository.CampaignRepository;
import serratec.info4.redes_socias.entity.Influencer;
import serratec.info4.redes_socias.repository.InfluencerRepository;

import org.springframework.stereotype.Service;
import org.springframework.web.multipart.MultipartFile;

import java.io.IOException;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;
import java.util.stream.Collectors;

@Service
public class CampaignService {

	private final CampaignRepository campaignRepository;
	private final BrandsRepository brandRepository;
	private final ValidationService validationService;
	private final InfluencerRepository influencerRepository;

	public CampaignService(CampaignRepository campaignRepository, BrandsRepository brandRepository,
			InfluencerRepository influencerRepository, ValidationService validationService) {
		this.campaignRepository = campaignRepository;
		this.brandRepository = brandRepository;
		this.influencerRepository = influencerRepository;
		this.validationService = validationService;
	}

	@Transactional(readOnly = true)
	public ResponseEntity<List<CampaignResponseDTO>> getAllCampaign() {
		List<Campaign> campaignList = campaignRepository.findAll();
		List<CampaignResponseDTO> campaignResponseDTOList = new ArrayList<>();

		for (Campaign campaign : campaignList) {
			campaignResponseDTOList.add(new CampaignResponseDTO(campaign));
		}

		return ResponseEntity.ok().body(campaignResponseDTOList);
	}

	@Transactional(readOnly = true)
	public ResponseEntity<List<CampaignResponseDTO>> getAllCampaignForBrands(Long id) {
		List<Campaign> campaignList = campaignRepository.findCampaignsByBrand_Id(id);
		List<CampaignResponseDTO> campaignResponseDTOList = new ArrayList<>();

		for (Campaign campaign : campaignList) {
			campaignResponseDTOList.add(new CampaignResponseDTO(campaign));
		}
		return ResponseEntity.ok().body(campaignResponseDTOList);
	}

    @Transactional(readOnly = true)
    public ResponseEntity<List<CampaignResponseDTO>> getAllCampaignForCustomer(Long id) {
        List<Campaign> campaignList = campaignRepository.findCampaignsByBrand_Customer_Id(id);
        List<CampaignResponseDTO> campaignResponseDTOList = new ArrayList<>();

        for (Campaign campaign : campaignList) {
            campaignResponseDTOList.add(new CampaignResponseDTO(campaign));
        }
        return ResponseEntity.ok().body(campaignResponseDTOList);
    }

    @Transactional(readOnly = true)
    public ResponseEntity<List<CampaignResponseDTO>> getAllCampaignForInfluencer(Long id) {
        List<Campaign> campaignList = campaignRepository.findCampaignsByInfluencer_Id(id);
        List<CampaignResponseDTO> campaignResponseDTOList = new ArrayList<>();

        for (Campaign campaign : campaignList) {
            campaignResponseDTOList.add(new CampaignResponseDTO(campaign));
        }
        return ResponseEntity.ok().body(campaignResponseDTOList);
    }

	@Transactional
	public Campaign create(Long brandId, CampaignRequestDTO req, MultipartFile file, String username)
			throws IOException {

		if (req == null || isBlank(req.getNome()) || isBlank(req.getDataInicio()) || isBlank(req.getDataTermino())
				|| isBlank(req.getObjetivo()) || isBlank(req.getGerente())) {
			throw new ValidationException("preencher todos os campos obrigatórios para prosseguir");
		}

		if (req.getInfluencerId() == null) {
			throw new ValidationException("Influencer é obrigatório para a campanha");
		}

		boolean hasFile = (file != null && !file.isEmpty());
		boolean hasLink = !isBlank(req.getFileLink());

		if (!hasFile && !hasLink) {
			throw new ValidationException("É obrigatório enviar um arquivo ou fornecer um link externo.");
		}

		if (hasLink && !validationService.isValidUrl(req.getFileLink())) {
			throw new ValidationException("O link da apresentação é inválido. Use um URL http ou https.");
		}

		Brands brand = brandRepository.findById(brandId)
				.orElseThrow(() -> new NotFoundException("Marca não encontrada"));

		Influencer influencer = influencerRepository.findById(req.getInfluencerId())
				.orElseThrow(() -> new NotFoundException("Influencer não encontrado"));

		LocalDate inicio = validationService.parseDate(req.getDataInicio());
		LocalDate termino = validationService.parseDate(req.getDataTermino());
		validationService.validateDateOrder(inicio, termino);

		Campaign c = new Campaign();
		c.setNome(req.getNome());
		c.setBrand(brand);
		c.setInfluencer(influencer);
		c.setDataInicio(inicio);
		c.setDataTermino(termino);
		c.setObjetivo(req.getObjetivo());
		c.setGerente(req.getGerente());
		c.setCriadoEm(LocalDateTime.now());
		c.setCriadoPor(username == null ? "system" : username);
		c.setStatus(StatusCampaing.EM_ANDAMENTO);

		if (hasFile) {
			validateAndAttachFile(c, file);
		} else {
			c.setFileName(null);
			c.setFileContentType(null);
			c.setFileData(null);
		}

		c.setFileLink(hasLink ? req.getFileLink() : null);

		return campaignRepository.save(c);
	}


	public Campaign getById(Long campaignId) {
		return campaignRepository.findById(campaignId)
				.orElseThrow(() -> new NotFoundException("Campanha não encontrada"));
	}

	public FileDownloadResponseDTO downloadPresentation(Long campaignId) {
		Campaign c = getById(campaignId);

		if (c.getFileData() == null) {
			throw new ValidationException("Apresentação não disponível para download (somente link externo).");
		}

		return new FileDownloadResponseDTO(c.getFileName(), c.getFileContentType(), c.getFileData().length,
				c.getFileData());
	}

	@Transactional
	public Campaign update(Long brandId, Long campaignId, CampaignUpdateRequestDTO req, MultipartFile file,
			String username) throws IOException {

		Campaign c = getById(campaignId);

		if (!c.getBrand().getId().equals(brandId))
			throw new ValidationException("Campanha não pertence à marca especificada");

		if (req.getInfluencerId() != null) {
			Influencer influencer = influencerRepository.findById(req.getInfluencerId())
					.orElseThrow(() -> new NotFoundException("Influencer não encontrado"));
			c.setInfluencer(influencer);
		}

		if (!LocalDate.now().isBefore(c.getDataInicio()))
			throw new ValidationException("Só é permitido editar antes da data de início");

		if (isBlank(req.getNome()) || isBlank(req.getObjetivo()) || isBlank(req.getGerente())
				|| isBlank(req.getDataInicio()) || isBlank(req.getDataTermino())) {
			throw new ValidationException("preencher todos os campos obrigatórios para prosseguir");
		}

		LocalDate inicio = validationService.parseDate(req.getDataInicio());
		LocalDate termino = validationService.parseDate(req.getDataTermino());
		validationService.validateDateOrder(inicio, termino);

		c.setNome(req.getNome());
		c.setDataInicio(inicio);
		c.setDataTermino(termino);
		c.setObjetivo(req.getObjetivo());
		c.setGerente(req.getGerente());

		if (file != null && !file.isEmpty()) {
			validateAndAttachFile(c, file);
		}

		if (!isBlank(req.getFileLink())) {
			if (!validationService.isValidUrl(req.getFileLink()))
				throw new ValidationException("O link da apresentação é inválido. Use http ou https.");
			c.setFileLink(req.getFileLink());
		}

		return campaignRepository.save(c);
	}

	@Transactional
	public Campaign updateStatus(Long brandId, Long campaignId, StatusCampaing statusCampaing, String username) {

		Campaign c = getById(campaignId);

		if (!c.getBrand().getId().equals(brandId)) {
			throw new ValidationException("Campanha não pertence à marca especificada");
		}

		if (c.getStatus() == statusCampaing) {
			throw new ValidationException("A campanha já está com este status");
		}

		c.setStatus(statusCampaing);

		return campaignRepository.save(c);
	}

    @Transactional
    public CampaignResponseDTO updateStatusCampaign(Long campaignId, CampaignStatusRequestDTO campaignStatusRequestDTO) {

        Campaign campaign = campaignRepository.findById(campaignId)
                .orElseThrow(()-> new CampaignNotFoundException("A campanha informada não existe"));

        campaign.setStatus(campaignStatusRequestDTO.getStatus());
        campaignRepository.save(campaign);
        return new CampaignResponseDTO(campaign);
    }

	private boolean isBlank(String s) {
		return s == null || s.isBlank();
	}

	private void validateAndAttachFile(Campaign c, MultipartFile file) throws IOException {
		String original = file.getOriginalFilename();
		if (!validationService.allowedExtension(original)) {
			throw new ValidationException("Formato de anexo não suportado");
		}
		c.setFileName(original);
		c.setFileContentType(file.getContentType());
		c.setFileData(file.getBytes());
	}

	private CampaignResponseDTO toResponse(Campaign c) {
		CampaignResponseDTO r = new CampaignResponseDTO();
		r.setId(c.getId());
		r.setNome(c.getNome());
		r.setDataInicio(c.getDataInicio());
		r.setDataTermino(c.getDataTermino());
		r.setObjetivo(c.getObjetivo());
		r.setGerente(c.getGerente());
		r.setFileName(c.getFileName());
		r.setCriadoEm(c.getCriadoEm());
		r.setCriadoPor(c.getCriadoPor());
		r.setBrandId(c.getBrand() != null ? c.getBrand().getId() : null);
		r.setNomeFantasiaBrand(c.getBrand() != null ? c.getBrand().getNomeFantasia() : null);
		r.setFileLink(c.getFileLink());
		return r;
	}
}
