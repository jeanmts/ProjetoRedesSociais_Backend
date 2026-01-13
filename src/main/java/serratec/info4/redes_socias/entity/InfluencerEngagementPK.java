package serratec.info4.redes_socias.entity;

import jakarta.persistence.Embeddable;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;

import java.io.Serializable;
import java.util.Objects;

@Embeddable
public class InfluencerEngagementPK implements Serializable {

    private static final long serialVersionUID = 1L;
    @ManyToOne
    @JoinColumn(name = "id_influencer")
    private Influencer influencer;

    @ManyToOne
    @JoinColumn(name = "id_engajamento")
    private Engagement engagement;


    public Influencer getInfluencer() {
        return influencer;
    }

    public void setInfluencer(Influencer influencer) {
        this.influencer = influencer;
    }

    public Engagement getEngagement() {
        return engagement;
    }

    public void setEngagement(Engagement engagement) {
        this.engagement = engagement;
    }

    @Override
    public boolean equals(Object o) {
        if (!(o instanceof InfluencerEngagementPK that)) return false;
        return Objects.equals(influencer, that.influencer) && Objects.equals(engagement, that.engagement);
    }

    @Override
    public int hashCode() {
        return Objects.hash(influencer, engagement);
    }
}
