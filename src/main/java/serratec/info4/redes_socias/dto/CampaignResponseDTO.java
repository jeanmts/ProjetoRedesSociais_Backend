package serratec.info4.redes_socias.dto;

import jakarta.persistence.Column;
import jakarta.persistence.EnumType;
import jakarta.persistence.Enumerated;
import jakarta.validation.constraints.NotNull;
import serratec.info4.redes_socias.entity.Campaign;
import serratec.info4.redes_socias.enums.StatusCampaing;

import java.time.LocalDate;
import java.time.LocalDateTime;

public class CampaignResponseDTO {

	private Long id;
	private String nome;
	private String objetivo;
	private String gerente;
	private LocalDate dataInicio;
	private LocalDate dataTermino;

    private StatusCampaing status;

	private String fileLink;
	private String fileName;

	private LocalDateTime criadoEm;
	private String criadoPor;

	private Long brandId;
	private String nomeFantasiaBrand;

	private Long influencerId;
	private String nomeInfluencer;

	public CampaignResponseDTO() {
	}

	public CampaignResponseDTO(Campaign campaign) {
		this.id = campaign.getId();
		this.nome = campaign.getNome();
		this.objetivo = campaign.getObjetivo();
		this.gerente = campaign.getGerente();
		this.dataInicio = campaign.getDataInicio();
		this.dataTermino = campaign.getDataTermino();
		this.status = campaign.getStatus();
		this.fileLink = campaign.getFileLink();
		this.fileName = campaign.getFileName();
		this.criadoEm = campaign.getCriadoEm();
		this.criadoPor = campaign.getCriadoPor();

		if (campaign.getBrand() != null) {
			this.brandId = campaign.getBrand().getId();
			this.nomeFantasiaBrand = campaign.getBrand().getNomeFantasia();
		}

		if (campaign.getInfluencer() != null) {
			this.influencerId = campaign.getInfluencer().getId();
			this.nomeInfluencer = campaign.getInfluencer().getNome();
		}
	}

	public Long getId() {
		return id;
	}

	public void setId(Long id) {
		this.id = id;
	}

	public String getNome() {
		return nome;
	}

	public void setNome(String nome) {
		this.nome = nome;
	}

	public String getObjetivo() {
		return objetivo;
	}

	public void setObjetivo(String objetivo) {
		this.objetivo = objetivo;
	}

	public String getGerente() {
		return gerente;
	}

	public void setGerente(String gerente) {
		this.gerente = gerente;
	}

	public LocalDate getDataInicio() {
		return dataInicio;
	}

	public void setDataInicio(LocalDate dataInicio) {
		this.dataInicio = dataInicio;
	}

	public LocalDate getDataTermino() {
		return dataTermino;
	}

	public void setDataTermino(LocalDate dataTermino) {
		this.dataTermino = dataTermino;
	}

    public StatusCampaing getStatus() {
        return status;
    }

    public void setStatus(StatusCampaing status) {
        this.status = status;
    }

    public String getFileName() {
		return fileName;
	}

	public void setFileName(String fileName) {
		this.fileName = fileName;
	}

	public LocalDateTime getCriadoEm() {
		return criadoEm;
	}

	public void setCriadoEm(LocalDateTime criadoEm) {
		this.criadoEm = criadoEm;
	}

	public String getCriadoPor() {
		return criadoPor;
	}

	public void setCriadoPor(String criadoPor) {
		this.criadoPor = criadoPor;
	}

	public Long getBrandId() {
		return brandId;
	}

	public void setBrandId(Long brandId) {
		this.brandId = brandId;
	}

	public String getNomeFantasiaBrand() {
		return nomeFantasiaBrand;
	}

	public void setNomeFantasiaBrand(String nomeFantasiaBrand) {
		this.nomeFantasiaBrand = nomeFantasiaBrand;
	}

	public String getFileLink() {
		return fileLink;
	}

	public void setFileLink(String fileLink) {
		this.fileLink = fileLink;
	}

	public Long getInfluencerId() {
		return influencerId;
	}

	public void setInfluencerId(Long influencerId) {
		this.influencerId = influencerId;
	}

	public String getNomeInfluencer() {
		return nomeInfluencer;
	}

	public void setNomeInfluencer(String nomeInfluencer) {
		this.nomeInfluencer = nomeInfluencer;
	}
}
