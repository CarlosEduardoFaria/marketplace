package stark.com.marketplace.registration.infrastructure.persistence.repository;

import org.springframework.data.repository.CrudRepository;
import org.springframework.data.repository.PagingAndSortingRepository;
import org.springframework.data.repository.query.Param;
import org.springframework.data.rest.core.annotation.RepositoryRestResource;
import org.springframework.data.rest.core.annotation.RestResource;
import stark.com.marketplace.registration.infrastructure.persistence.entity.Customer;
import stark.com.marketplace.registration.infrastructure.persistence.entity.projection.CustomerExcept;

import java.util.List;
import java.util.UUID;

@RepositoryRestResource(excerptProjection = CustomerExcept.class)
public interface CustomerEntityRepository extends PagingAndSortingRepository<Customer, UUID>, CrudRepository<Customer, UUID> {

    List<Customer> findByFirstNameStartingWithIgnoreCase(@Param("firstName") String firstName);

    @Override
    @RestResource (exported=false)
    void deleteById(UUID id);
}
