package com.customer.customer_service.service;

import com.customer.customer_service.data.Customer;
import com.customer.customer_service.data.CustomerRepository;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class CustomerService {

    private final CustomerRepository repository;

    public CustomerService(CustomerRepository repository) {
        this.repository = repository;
    }

    // Register
    public Customer register(Customer customer) {
        return repository.save(customer);
    }

    public Customer login(String email, String password) {
        Optional<Customer> c = repository.findByEmail(email);
        if(c.isPresent() && c.get().getPassword().equals(password)) {
            return c.get(); // login successful
        }
        return null; // invalid credentials
    }


    // GET all
    public List<Customer> getAll() {
        return repository.findAll();
    }

    // GET by ID
    public Customer getById(int id) {
        return repository.findById(id).orElse(null);
    }

    // UPDATE
    public Customer updateCustomer(int id, Customer updated) {
        return repository.findById(id)
                .map(existing -> {
                    existing.setName(updated.getName());
                    existing.setEmail(updated.getEmail());
                    existing.setPhone(updated.getPhone());
                    return repository.save(existing);
                })
                .orElse(null);
    }

    // DELETE
    public void delete(int id) {
        repository.deleteById(id);
    }
}
