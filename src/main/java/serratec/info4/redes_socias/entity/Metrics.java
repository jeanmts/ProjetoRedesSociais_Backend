package serratec.info4.redes_socias.entity;

import com.fasterxml.jackson.annotation.JsonIgnore;
import jakarta.persistence.*;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;

@Entity
@Table(name = "metricas")
public class Metrics {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @NotNull(message = "O numero de seguidores deve ser informado!")
    @Column(name = "numero_de_seguidores")
    private Long numeroSeguidores;

    @Column(name = "url_publicao")
    @NotBlank(message = "A url da publicação deve ser informada!")
    private String urlPublicacao;

    @Size(min = 5, max = 100, message = "A descrição no minimo deve ter 5 caracteres e no maximo 100")
    @NotBlank(message = "Uma descrição do post deve ser informada!")
    private String descricao;

    @ManyToOne
    @JoinColumn(name = "id_influencer")
    private Influencer influencer;

    public Metrics() {
    }

    public Metrics(Long id, Long numeroSeguidores, String urlPublicacao, String descricao, Influencer influencer) {
        this.id = id;
        this.numeroSeguidores = numeroSeguidores;
        this.urlPublicacao = urlPublicacao;
        this.descricao = descricao;
        this.influencer = influencer;
    }

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public Long getNumeroSeguidores() {
        return numeroSeguidores;
    }

    public void setNumeroSeguidores(Long numeroSeguidores) {
        this.numeroSeguidores = numeroSeguidores;
    }

    public String getUrlPublicacao() {
        return urlPublicacao;
    }

    public void setUrlPublicacao(String urlPublicacao) {
        this.urlPublicacao = urlPublicacao;
    }

    public String getDescricao() {
        return descricao;
    }

    public void setDescricao(String descricao) {
        this.descricao = descricao;
    }

    public Influencer getInfluencer() {
        return influencer;
    }

    public void setInfluencer(Influencer influencer) {
        this.influencer = influencer;
    }
}
