package serratec.info4.redes_socias.entity;

import com.fasterxml.jackson.annotation.JsonIgnore;
import jakarta.persistence.*;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;

import java.util.*;

@Entity
@Table(name = "influencer")
public class Influencer {

	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private Long id;

	@NotBlank(message = "O campo nome é obrigatório!")
	@Size(min = 3, message = "O nome deve conter pelo menos 3 caracteres")
	private String nome;

	@NotBlank(message = "O campo perfil social é obrigatório!")
	private String perfilSocial;

    @Size(min = 3, max = 50,message = "A segmentação no minimo  deve ter 3 caracteres e no maximo 50")
    @NotBlank(message = "A segmentação do influencer deve ser informada")
    private String segmentacao;

    @JsonIgnore
    @OneToMany(mappedBy = "influencer", fetch = FetchType.EAGER)
    private List<Metrics> metricas;

	@OneToOne(cascade = CascadeType.ALL)
	@JoinColumn(name = "id_usuario")
	private Users users;
	
	@JsonIgnore
	@OneToMany(mappedBy = "influencer")
	private List<Campaign> campanhas;


    public Influencer() {
    }
    public Influencer(Long id, String nome, String contato, String perfilSocial, String email, Users users) {
        this.id = id;
        this.nome = nome;
        this.perfilSocial = perfilSocial;
        this.users = users;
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
	
	public List<Campaign> getCampanhas() {
	    return campanhas;
	}

	public void setCampanhas(List<Campaign> campanhas) {
	    this.campanhas = campanhas;
	}


}
