package com.customer.customer_service.controller;

import com.customer.customer_service.data.Customer;
import com.customer.customer_service.service.CustomerService;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/customers")
@CrossOrigin(origins = "http://localhost:3009") // match your React port
public class CustomerController {

    private final CustomerService service;

    public CustomerController(CustomerService service) {
        this.service = service;
    }

    // REGISTER
    @PostMapping("/register")
    public Customer register(@RequestBody Customer customer) {
        return service.register(customer);
    }

    // LOGIN
    @PostMapping("/login")
    public Customer login(@RequestBody Customer req) {
        return service.login(req.getEmail(), req.getPassword());
    }


    // GET all customers
    @GetMapping
    public List<Customer> getAll() {
        return service.getAll();
    }

    // GET by ID
    @GetMapping("/{id}")
    public Customer getById(@PathVariable int id) {
        return service.getById(id);
    }

    // UPDATE
    @PutMapping("/{id}")
    public Customer update(@PathVariable int id, @RequestBody Customer customer) {
        return service.updateCustomer(id, customer);
    }

    // DELETE
    @DeleteMapping("/{id}")
    public void delete(@PathVariable int id) {
        service.delete(id);
    }
}
