package serratec.info4.redes_socias.dto;

import com.fasterxml.jackson.annotation.JsonIgnore;
import jakarta.persistence.*;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;
import serratec.info4.redes_socias.entity.Influencer;
import serratec.info4.redes_socias.entity.Metrics;

public class MetricsResponseDTO {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @NotNull(message = "O numero de seguidores deve ser informado!")
    @Column(name = "numero_de_seguidores")
    private Long numeroSeguidores;

    @Column(name = "url_publicao")
    private String urlPublicacao;

    @Size(min = 5, max = 100, message = "A descrição no minimo deve ter 5 caracteres e no maximo 100")
    @NotBlank(message = "Uma descrição do post deve ser informada!")
    private String descricao;

    @ManyToOne
    @JoinColumn(name = "id_influencer")
    private Influencer influencer;

    public MetricsResponseDTO() {
    }
    public MetricsResponseDTO(Metrics metrics) {
        this.id = metrics.getId();
        this.numeroSeguidores = metrics.getNumeroSeguidores();
        this.urlPublicacao = metrics.getUrlPublicacao();
        this.descricao = metrics.getDescricao();
        this.influencer = metrics.getInfluencer();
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
