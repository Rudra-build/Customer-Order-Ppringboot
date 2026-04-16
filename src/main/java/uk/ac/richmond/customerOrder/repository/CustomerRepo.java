package uk.ac.richmond.customerOrder.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import uk.ac.richmond.customerOrder.entity.Customer;

import java.util.List;


@Repository
public interface CustomerRepo extends JpaRepository<Customer, Integer> {

    public List<Customer> findByName(String name);

}
