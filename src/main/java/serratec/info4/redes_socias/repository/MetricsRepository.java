package serratec.info4.redes_socias.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import serratec.info4.redes_socias.entity.Metrics;

import java.util.List;

@Repository
public interface MetricsRepository extends JpaRepository<Metrics, Long> {
    List<Metrics> findAllByInfluencer_Id(Long influencerId);
}
