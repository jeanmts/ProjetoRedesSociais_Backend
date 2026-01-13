package serratec.info4.redes_socias.repository;

import serratec.info4.redes_socias.entity.Brands;
import serratec.info4.redes_socias.entity.Campaign;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.List;

public interface CampaignRepository extends JpaRepository<Campaign, Long> {

    List<Campaign> findCampaignsByBrand_Id(Long brandId);

    List<Campaign> findCampaignsByBrand_Customer_Id(Long brandCustomerId);

    List<Campaign> findCampaignsByInfluencer_Id(Long influencerId);

}

