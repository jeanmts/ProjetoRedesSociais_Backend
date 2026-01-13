package serratec.info4.redes_socias.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import serratec.info4.redes_socias.entity.BrandsEngagement;
import serratec.info4.redes_socias.entity.BrandsEngagementPK;

@Repository
public interface BrandsEngagementRepository extends JpaRepository<BrandsEngagement, BrandsEngagementPK> {
}
