package serratec.info4.redes_socias.entity;

import jakarta.persistence.EmbeddedId;
import jakarta.persistence.Entity;
import jakarta.persistence.Table;

@Entity
@Table(name = "influencer_engajamento")
public class InfluencerEngagement {

    @EmbeddedId
    private InfluencerEngagementPK id = new InfluencerEngagementPK();

    public InfluencerEngagement() {
    }

    public InfluencerEngagement(Influencer influencer, Engagement engagement) {
        this.id.setInfluencer(influencer);
        this.id.setEngagement(engagement);
    }

    public InfluencerEngagementPK getId() {
        return id;
    }

    public void setId(InfluencerEngagementPK id) {
        this.id = id;
    }
}
