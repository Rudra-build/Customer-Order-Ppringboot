package uk.ac.richmond.customerOrder.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import uk.ac.richmond.customerOrder.entity.Orderr;

import java.time.LocalDate;
import java.util.List;


@Repository
public interface OrderRepo extends JpaRepository<Orderr, Integer> {

     public List<Orderr> findByDateBetween(LocalDate from_, LocalDate to_);
}
