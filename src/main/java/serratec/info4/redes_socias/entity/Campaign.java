package serratec.info4.redes_socias.entity;

import jakarta.persistence.*;
import jakarta.validation.constraints.NotNull;
import serratec.info4.redes_socias.enums.StatusCampaing;
import serratec.info4.redes_socias.enums.StatusMark;

import java.time.LocalDate;
import java.time.LocalDateTime;

@Entity
@Table(name = "campanhas")
public class Campaign {

	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private Long id;

	@Column(nullable = false)
	private String nome;

	@ManyToOne
	@JoinColumn(name = "brand_id", nullable = false)
	private Brands brand;
	
	@ManyToOne
	@JoinColumn(name = "influencer_id", nullable = false)
	private Influencer influencer;

	private LocalDate dataInicio;
	private LocalDate dataTermino;

	@Column(nullable = false)
	private String objetivo;

	@Column(nullable = false)
	private String gerente;
	
	private String fileLink;

	@Lob
	private byte[] fileData;

	private String fileName;

	private String fileContentType;

    @Column(name = "status_campanha")
    @NotNull(message = "O status da campanha deve ser informado| (EM_ANDAMENTO, FINALIZADA, CANCELADA)")
    @Enumerated(EnumType.STRING)
    private StatusCampaing status;

	private LocalDateTime criadoEm;

	private String criadoPor;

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

	public Brands getBrand() {
		return brand;
	}

	public void setBrand(Brands brand) {
		this.brand = brand;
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

	public byte[] getFileData() {
		return fileData;
	}

	public void setFileData(byte[] fileData) {
		this.fileData = fileData;
	}

	public String getFileName() {
		return fileName;
	}

	public void setFileName(String fileName) {
		this.fileName = fileName;
	}

	public String getFileContentType() {
		return fileContentType;
	}

	public void setFileContentType(String fileContentType) {
		this.fileContentType = fileContentType;
	}

    public StatusCampaing getStatus() {
        return status;
    }

    public void setStatus(StatusCampaing status) {
        this.status = status;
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
	
	public String getFileLink() {
		return fileLink;
	}

	public void setFileLink(String fileLink) {
		this.fileLink = fileLink;
	}
	
	public Influencer getInfluencer() {
	    return influencer;
	}

	public void setInfluencer(Influencer influencer) {
	    this.influencer = influencer;
	}


}
