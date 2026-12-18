package stark.com.marketplace.registration.infrastructure.persistence.repository;

import org.springframework.data.repository.CrudRepository;
import stark.com.marketplace.registration.infrastructure.persistence.entity.Customer;

import java.util.UUID;

public interface CustomerEntityRepository extends CrudRepository<Customer, UUID> {


}
