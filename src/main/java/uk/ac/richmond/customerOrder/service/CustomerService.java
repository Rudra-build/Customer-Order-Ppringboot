package uk.ac.richmond.customerOrder.service;


import jakarta.persistence.EntityNotFoundException;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.stereotype.Service;
import uk.ac.richmond.customerOrder.entity.Customer;
import uk.ac.richmond.customerOrder.entity.Orderr;
import uk.ac.richmond.customerOrder.repository.CustomerRepo;

import java.util.List;
import java.util.Optional;

@Service
public class CustomerService implements UserDetailsService {

    @Autowired
    private CustomerRepo customerRepo;

    public List<Customer> getAllCustomers()
    {
        return customerRepo.findAll();
    }
    public Optional<Customer> getCustomerById(int id)
    {
        return customerRepo.findById(id);
    }

    public Customer addCustomer(Customer customer)
    {
        return customerRepo.save(customer);
    }
    public List<Customer> getCustomersByName(String name)
    {
        return customerRepo.findByName(name);
    }

    public List<Orderr> getOrdersOfACustomer(int id)
    {
        Customer cust = customerRepo.findById(id)
                .orElseThrow(() -> new EntityNotFoundException("id does not exist"));
        return cust.getOrders();
    }

    @Override
    public UserDetails loadUserByUsername(String username) throws UsernameNotFoundException {
        return null;
    }
}
