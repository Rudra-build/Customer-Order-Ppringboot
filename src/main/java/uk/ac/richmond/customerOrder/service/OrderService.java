package uk.ac.richmond.customerOrder.service;


import jakarta.persistence.EntityNotFoundException;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import uk.ac.richmond.customerOrder.entity.Orderr;
import uk.ac.richmond.customerOrder.repository.OrderRepo;

import java.time.LocalDate;
import java.util.List;
import java.util.Optional;

@Service
public class OrderService {

    @Autowired
    private OrderRepo orderRepo;


    public List<Orderr> getAllOrders()
    {
       return orderRepo.findAll();
    }

    public List<Orderr> getOrdersFromDateToDate(LocalDate from_, LocalDate to_)
    {
        return orderRepo.findByDateBetween(from_, to_);
    }

    public Optional<Orderr> updateOrder(int id, Orderr o)
    {

            return orderRepo.findById(id)
                    .map(ord ->
                    {
                        ord.setDate(o.getDate());
                        ord.setTotal(o.getTotal());
                        return ord;
                    });

    }

    public void deleteOrder(int id) {
        orderRepo.deleteById(id);

    }

    public Orderr findById(int id)
    {
        return orderRepo.findById(id)
                .orElse(null);
    }


}
