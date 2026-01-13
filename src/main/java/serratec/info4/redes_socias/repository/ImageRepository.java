package serratec.info4.redes_socias.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import serratec.info4.redes_socias.entity.Engagement;
import serratec.info4.redes_socias.entity.Image;

import java.util.List;
import java.util.Optional;

@Repository
public interface ImageRepository extends JpaRepository<Image, Long> {
    Optional<List<Image>> findByEngagement(Engagement engagement);
}
