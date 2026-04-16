package uk.ac.richmond.customerOrder.controller;


import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import uk.ac.richmond.customerOrder.entity.Orderr;
import uk.ac.richmond.customerOrder.service.OrderService;

import java.time.LocalDate;
import java.util.List;

@RestController
@RequestMapping("/orders")
public class OrderController {
    @Autowired
    private OrderService orderService;
    @GetMapping
    public List<Orderr> getAllOrdersFromDateToDate(@RequestParam(required = false) LocalDate from_,@RequestParam(required = false) LocalDate to_)
    {
        if( from_ != null && to_ != null)
        {
            return orderService.getOrdersFromDateToDate(from_, to_);
        }
        return orderService.getAllOrders();

    }

    @PutMapping("/{id}")
    public ResponseEntity<?> updateOrder(@PathVariable int id, @RequestBody Orderr o)
    {
        return orderService.updateOrder(id, o)
                .map(ord -> ResponseEntity.status(200).body(ord))
                .orElseGet(() -> ResponseEntity.status(404).build());

    }

    @DeleteMapping("/{id}")
    public ResponseEntity<?> deleteOrder(@PathVariable int id)
    {
         if(orderService.findById(id) != null)
         {
             orderService.deleteOrder(id);
             return  ResponseEntity.status(204).build();
         }
         return ResponseEntity.status(404).build();

    }




}
