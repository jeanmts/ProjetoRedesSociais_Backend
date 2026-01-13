package serratec.info4.redes_socias.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;
import serratec.info4.redes_socias.entity.Influencer;

// Importações JPA e Jackson removidas

public class MetricsRequestDTO {


    @NotNull(message = "O numero de seguidores deve ser informado!")
    private Long numeroSeguidores;

    private String urlPublicacao;

    @Size(min = 5, max = 100, message = "A descrição no minimo deve ter 5 caracteres e no maximo 100")
    @NotBlank(message = "Uma descrição do post deve ser informada!")
    private String descricao;

    //
    @NotNull(message = "O ID do Influencer deve ser informado!")
    private Influencer influencer;

    // Construtor padrão (obrigatório para o Jackson/Spring)
    public MetricsRequestDTO() {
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

    public void setInfluencerId(Influencer influencer) {
        this.influencer = influencer;
    }
}