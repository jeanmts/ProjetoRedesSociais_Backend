package serratec.info4.redes_socias.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import serratec.info4.redes_socias.entity.CustomerBrands;
import serratec.info4.redes_socias.entity.CustomerBrandsPK;

@Repository
public interface CustomerBrandsRepository extends JpaRepository<CustomerBrands, CustomerBrandsPK> {
}
