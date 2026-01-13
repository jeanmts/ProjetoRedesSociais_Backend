package serratec.info4.redes_socias.entity;

import com.fasterxml.jackson.annotation.JsonIgnore;
import jakarta.persistence.*;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotEmpty;
import jakarta.validation.constraints.NotNull;

import java.time.LocalDateTime;
import java.util.List;

@Entity
@Table(name = "engajamento")
public class Engagement {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(name = "data_criacao")
    private LocalDateTime dataCriacao;

    @JsonIgnore
    @NotEmpty(message = "O print do perfil deve ser inserido!")
    @OneToMany(mappedBy = "engagement", cascade = CascadeType.ALL, orphanRemoval = true)
    private List<Image> images;

    @NotEmpty(message = "Uma ou mais urls da publicação devem ser informadas!")
    @Column(name = "url_publicacao")
    private List<String> urlPublicacao;

    @NotNull(message = "O número de visualizações é obrigatório")
    @Min(0)
    private Integer visualizacoes;

    @NotNull(message = "O número de interações é obrigatório")
    @Min(0)
    private Integer interacoes;

    @NotNull(message = "Atividades do perfil é obrigatório")
    @Min(0)
    @Column(name = "atividades_perfil")
    private Integer atividadesPerfil;

    @NotNull(message = "Visualização de seguidores é obrigatório")
    @Min(0)
    @Column(name = "visualizacoes_seguidores")
    private Integer visualizacoesSeguidores;

    @NotNull(message = "Visualização de não seguidores é obrigatório")
    @Min(0)
    @Column(name = "visualizacoes_nao_seguidores")
    private Integer visualizacoesNaoSeguidores;

    @NotNull(message = "O número de curtidas é obrigatório")
    @Min(0)
    private Integer curtidas;

    @NotNull(message = "O número de comentários é obrigatório")
    @Min(0)
    @Column(name = "total_comentarios")
    private Integer totalComentarios;

    @NotNull(message = "O número de reposts é obrigatório")
    @Min(0)
    private Integer reposts;

    @NotNull(message = "O número de salvamentos é obrigatório")
    @Min(0)
    private Integer salvamentos;

    @NotNull(message = "O número de compartilhamentos é obrigatório")
    @Min(0)
    private Integer compartilhamentos;

    @NotNull(message = "Visitas ao perfil é obrigatório")
    @Min(0)
    @Column(name = "visitas_perfil")
    private Integer visitasPerfil;

    @NotNull(message = "Novos seguidores (começaram a seguir) é obrigatório")
    @Min(0)
    @Column(name = "novos_seguidores")
    private Integer novosSeguidores;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "id_influencer", nullable = false)
    private Influencer influencer;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "id_marca", nullable = false)
    private Brands brands;

    public Engagement() {
    }

    public Engagement(Long id, LocalDateTime dataCriacao, List<Image> images, List<String> urlPublicacao, Integer visualizacoes, Integer interacoes, Integer atividadesPerfil, Integer visualizacoesSeguidores, Integer visualizacoesNaoSeguidores, Integer curtidas, Integer totalComentarios, Integer reposts, Integer salvamentos, Integer compartilhamentos, Integer visitasPerfil, Integer novosSeguidores, Influencer influencer, Brands brands) {
        this.id = id;
        this.dataCriacao = dataCriacao;
        this.images = images;
        this.urlPublicacao = urlPublicacao;
        this.visualizacoes = visualizacoes;
        this.interacoes = interacoes;
        this.atividadesPerfil = atividadesPerfil;
        this.visualizacoesSeguidores = visualizacoesSeguidores;
        this.visualizacoesNaoSeguidores = visualizacoesNaoSeguidores;
        this.curtidas = curtidas;
        this.totalComentarios = totalComentarios;
        this.reposts = reposts;
        this.salvamentos = salvamentos;
        this.compartilhamentos = compartilhamentos;
        this.visitasPerfil = visitasPerfil;
        this.novosSeguidores = novosSeguidores;
        this.influencer = influencer;
        this.brands = brands;
    }

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public LocalDateTime getDataCriacao() {
        return dataCriacao;
    }

    public void setDataCriacao(LocalDateTime dataCriacao) {
        this.dataCriacao = dataCriacao;
    }

    public List<Image> getImages() {
        return images;
    }

    public void setImages(List<Image> images) {
        this.images = images;
    }

    public List<String> getUrlPublicacao() {
        return urlPublicacao;
    }

    public void setUrlPublicacao(List<String> urlPublicacao) {
        this.urlPublicacao = urlPublicacao;
    }

    public Integer getVisualizacoes() {
        return visualizacoes;
    }

    public void setVisualizacoes(Integer visualizacoes) {
        this.visualizacoes = visualizacoes;
    }

    public Integer getInteracoes() {
        return interacoes;
    }

    public void setInteracoes(Integer interacoes) {
        this.interacoes = interacoes;
    }

    public Integer getAtividadesPerfil() {
        return atividadesPerfil;
    }

    public void setAtividadesPerfil(Integer atividadesPerfil) {
        this.atividadesPerfil = atividadesPerfil;
    }

    public Integer getVisualizacoesSeguidores() {
        return visualizacoesSeguidores;
    }

    public void setVisualizacoesSeguidores(Integer visualizacoesSeguidores) {
        this.visualizacoesSeguidores = visualizacoesSeguidores;
    }

    public Integer getVisualizacoesNaoSeguidores() {
        return visualizacoesNaoSeguidores;
    }

    public void setVisualizacoesNaoSeguidores(Integer visualizacoesNaoSeguidores) {
        this.visualizacoesNaoSeguidores = visualizacoesNaoSeguidores;
    }

    public Integer getCurtidas() {
        return curtidas;
    }

    public void setCurtidas(Integer curtidas) {
        this.curtidas = curtidas;
    }

    public Integer getTotalComentarios() {
        return totalComentarios;
    }

    public void setTotalComentarios(Integer totalComentarios) {
        this.totalComentarios = totalComentarios;
    }

    public Integer getReposts() {
        return reposts;
    }

    public void setReposts(Integer reposts) {
        this.reposts = reposts;
    }

    public Integer getSalvamentos() {
        return salvamentos;
    }

    public void setSalvamentos(Integer salvamentos) {
        this.salvamentos = salvamentos;
    }

    public Integer getCompartilhamentos() {
        return compartilhamentos;
    }

    public void setCompartilhamentos(Integer compartilhamentos) {
        this.compartilhamentos = compartilhamentos;
    }

    public Integer getVisitasPerfil() {
        return visitasPerfil;
    }

    public void setVisitasPerfil(Integer visitasPerfil) {
        this.visitasPerfil = visitasPerfil;
    }

    public Integer getNovosSeguidores() {
        return novosSeguidores;
    }

    public void setNovosSeguidores(Integer novosSeguidores) {
        this.novosSeguidores = novosSeguidores;
    }

    public Influencer getInfluencer() {
        return influencer;
    }

    public void setInfluencer(Influencer influencer) {
        this.influencer = influencer;
    }

    public Brands getBrands() {
        return brands;
    }

    public void setBrands(Brands brands) {
        this.brands = brands;
    }
}
