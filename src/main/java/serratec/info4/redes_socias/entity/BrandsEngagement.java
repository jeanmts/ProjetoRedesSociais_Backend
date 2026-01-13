package serratec.info4.redes_socias.entity;

import jakarta.persistence.Column;
import jakarta.persistence.EmbeddedId;
import jakarta.persistence.Entity;
import jakarta.persistence.Table;

import java.time.LocalDate;

@Entity
@Table(name = "marca_engajamento")
public class BrandsEngagement {

    @EmbeddedId
    private BrandsEngagementPK id = new BrandsEngagementPK();

    @Column(name = "data_criacao")
    private LocalDate dataCriacao;

    public BrandsEngagement() {
    }

    public BrandsEngagement(Brands brands, Engagement engagement, LocalDate dataCriacao) {
        this.id.setBrands(brands);
        this.id.setEngagement(engagement);
        this.dataCriacao = dataCriacao;
    }

    public BrandsEngagementPK getId() {
        return id;
    }

    public void setId(BrandsEngagementPK id) {
        this.id = id;
    }

    public LocalDate getDataCriacao() {
        return dataCriacao;
    }

    public void setDataCriacao(LocalDate dataCriacao) {
        this.dataCriacao = dataCriacao;
    }
}
