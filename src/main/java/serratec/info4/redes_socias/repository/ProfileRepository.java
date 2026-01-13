package serratec.info4.redes_socias.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;
import serratec.info4.redes_socias.entity.Profile;

import java.util.Optional;

@Repository
public interface ProfileRepository extends JpaRepository<Profile, Long> {
    @Query(value = "select p from Profile p where p.nome = :nome")
    Optional<Profile> getProfile(@Param("nome") String nome);

    Optional<Object> findByNome(String nome);
}
