package serratec.info4.redes_socias.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import serratec.info4.redes_socias.entity.InfluencerEngagement;
import serratec.info4.redes_socias.entity.InfluencerEngagementPK;

@Repository
public interface InfluencerEngagementRepository extends JpaRepository<InfluencerEngagement, InfluencerEngagementPK > {
}
