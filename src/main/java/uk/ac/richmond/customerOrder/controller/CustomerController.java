package uk.ac.richmond.customerOrder.controller;


import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import uk.ac.richmond.customerOrder.entity.Customer;
import uk.ac.richmond.customerOrder.entity.Orderr;
import uk.ac.richmond.customerOrder.service.CustomerService;

import java.util.List;

@RestController
@RequestMapping("/customers")
public class CustomerController {

    @Autowired
    private CustomerService customerService;


    @GetMapping
    public List<Customer> getAllCustomers()
    {
        return customerService.getAllCustomers();
    }

    @GetMapping("/{id}")
    public Customer getCustomerById(@PathVariable int id)
    {
        if(customerService.getCustomerById(id).isPresent())
        {
            return customerService.getCustomerById(id).get();
        }
        return null;
    }

    @GetMapping("/{id}/orders")
    public List<Orderr> getOrdersOfACustomer(@PathVariable Integer id)
    {
        return customerService.getOrdersOfACustomer(id);
    }
}
