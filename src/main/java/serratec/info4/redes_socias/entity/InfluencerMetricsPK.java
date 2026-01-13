package serratec.info4.redes_socias.entity;

import jakarta.persistence.Embeddable;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;


import java.io.Serializable;
import java.time.LocalDateTime;
import java.util.Objects;

@Embeddable
public class InfluencerMetricsPK implements Serializable {
    private static final long serialVersionUID = 1L;

    @ManyToOne
    @JoinColumn(name = "id_influencer")
    private Influencer influencer;

    @ManyToOne
    @JoinColumn(name = "id_metric")
    private Metrics metrics;

    public Influencer getInfluencer() {
        return influencer;
    }

    public void setInfluencer(Influencer influencer) {
        this.influencer = influencer;
    }

    public Metrics getMetrics() {
        return metrics;
    }

    public void setMetrics(Metrics metrics) {
        this.metrics = metrics;
    }


    @Override
    public boolean equals(Object o) {
        if (!(o instanceof InfluencerMetricsPK that)) return false;
        return Objects.equals(influencer, that.influencer) && Objects.equals(metrics, that.metrics);
    }

    @Override
    public int hashCode() {
        return Objects.hash(influencer, metrics);
    }
}
