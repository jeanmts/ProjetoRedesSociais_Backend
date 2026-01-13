package serratec.info4.redes_socias.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;
import serratec.info4.redes_socias.entity.Brands;

import java.util.List;
import java.util.Optional;

@Repository
public interface BrandsRepository extends JpaRepository<Brands, Long> {
    List<Brands> findBrandsByCustomer_Id(Long customerId);
    Optional<Brands> findBrandsByCnpj(String cnpj);

    @Query("""
    SELECT  m 
    FROM Brands m 
    JOIN Campaign c ON c.brand.id = m.id 
    WHERE c.influencer.id = :id
""")
    List<Brands> findBrandsByInfluencer(@Param("id") Long id);
 }
