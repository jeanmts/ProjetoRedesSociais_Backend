package serratec.info4.redes_socias.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import serratec.info4.redes_socias.entity.Customer;
import serratec.info4.redes_socias.entity.Users;

import java.util.Optional;

@Repository
public interface CustomerRepository extends JpaRepository<Customer, Long> {
    Optional<Users> findCustomerByUsers_Id(Long usersId);

    Optional<Customer> findCustomerByUsers_Email(String usersEmail);
    
    Optional<Customer> findByUsers_Id(Long usersId);
}
