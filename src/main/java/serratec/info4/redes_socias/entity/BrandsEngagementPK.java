package serratec.info4.redes_socias.entity;

import jakarta.persistence.Embeddable;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;

import java.io.Serializable;
import java.util.Objects;

@Embeddable
public class BrandsEngagementPK implements Serializable {

    private static final long serialVersionUID = 1L;

    @ManyToOne
    @JoinColumn(name = "id_marca")
    private Brands brands;

    @ManyToOne
    @JoinColumn(name = "id_engajamento")
    private Engagement engagement;

    public Brands getBrands() {
        return brands;
    }

    public void setBrands(Brands brands) {
        this.brands = brands;
    }

    public Engagement getEngagement() {
        return engagement;
    }

    public void setEngagement(Engagement engagement) {
        this.engagement = engagement;
    }
    @Override
    public boolean equals(Object o) {
        if (!(o instanceof BrandsEngagementPK that)) return false;
        return Objects.equals(brands, that.brands) && Objects.equals(engagement, that.engagement);
    }

    @Override
    public int hashCode() {
        return Objects.hash(brands, engagement);
    }
}
