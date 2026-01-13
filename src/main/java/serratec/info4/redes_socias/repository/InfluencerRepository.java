package serratec.info4.redes_socias.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import serratec.info4.redes_socias.entity.Influencer;

import java.util.Optional;


@Repository
public interface InfluencerRepository extends JpaRepository<Influencer, Long> {
    Optional<Influencer> findInfluencerByUsers_Email(String usersEmail);
    
    Optional<Influencer> findByUsers_Id(Long usersId);
}
