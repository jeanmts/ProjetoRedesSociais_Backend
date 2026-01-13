package serratec.info4.redes_socias.dto;

import jakarta.persistence.*;
import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;
import serratec.info4.redes_socias.entity.Influencer;
import serratec.info4.redes_socias.entity.Metrics;
import serratec.info4.redes_socias.entity.Users;

import java.util.List;

public class InfluencerResponseDTO {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @NotBlank(message = "O campo nome é obrigatório!")
    @Size(min = 3, message = "O nome deve conter pelo menos 3 caracteres")
    private String nome;

	@NotBlank(message = "O campo perfil social é obrigatório!")
	private String perfilSocial;

    @Size(min = 3, max = 50,message = "A segmentação no minimo  deve ter 3 caracteres e no maximo 50")
    @NotBlank(message = "A segmentação do post deve ser informada")
    private String segmentacao;

    @OneToMany
    @JoinColumn(name = "id_metrica")
    private List<Metrics> metricas;

    private Users users;

    public InfluencerResponseDTO() {
    }

    public InfluencerResponseDTO(Influencer influencer) {
        this.id = influencer.getId();
        this.nome = influencer.getNome();
        this.perfilSocial = influencer.getPerfilSocial();
        this.segmentacao = influencer.getSegmentacao();
        this.metricas = influencer.getMetricas();
        this.users = influencer.getUsers();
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


	public String getPerfilSocial() {
		return perfilSocial;
	}

	public void setPerfilSocial(String perfilSocial) {
		this.perfilSocial = perfilSocial;
	}

    public String getSegmentacao() {
        return segmentacao;
    }

    public void setSegmentacao(String segmentacao) {
        this.segmentacao = segmentacao;
    }

    public List<Metrics> getMetricas() {
        return metricas;
    }

    public void setMetricas(List<Metrics> metricas) {
        this.metricas = metricas;
    }

    public Users getUsers() {
		return users;
	}

	public void setUsers(Users users) {
		this.users = users;
	}

   
}
