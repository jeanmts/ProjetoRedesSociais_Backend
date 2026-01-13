package serratec.info4.redes_socias.entity;

import jakarta.persistence.Column;
import jakarta.persistence.EmbeddedId;
import jakarta.persistence.Entity;
import jakarta.persistence.Table;

import java.time.LocalDate;

@Entity
@Table(name = "influencer_metric")
public class InfluencerMetrics {


    @EmbeddedId
    private InfluencerMetricsPK id = new InfluencerMetricsPK();

    @Column(name = "data_criacao")
    private LocalDate dataCriacao;

    public InfluencerMetrics() {
    }

    public InfluencerMetrics(Influencer influencer, Metrics metrics) {
        this.id.setInfluencer(influencer);
        this.id.setMetrics(metrics);
        this.dataCriacao = dataCriacao;
    }


    public InfluencerMetricsPK getId() {
        return id;
    }

    public void setId(InfluencerMetricsPK id) {
        this.id = id;
    }

    public LocalDate getDataCriacao() {
        return dataCriacao;
    }

    public void setDataCriacao(LocalDate dataCriacao) {
        this.dataCriacao = dataCriacao;
    }
}
