package com.but3.projetJPA.ressources;

import com.but3.projetJPA.beans.Customer;
import com.but3.projetJPA.repository.CustomerRepository;
import org.apache.commons.collections4.IteratorUtils;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping(value = "/customers")
public class CustomerResource {
    @Autowired
    private CustomerRepository customerRepository;

    @GetMapping
    public ResponseEntity<List<Customer>> getCustomers() {
        Iterable<Customer> customers = customerRepository.findAll();
        return new ResponseEntity<>(IteratorUtils.toList(customers.iterator()), HttpStatus.OK);
    }

    @PostMapping(consumes = MediaType.APPLICATION_JSON_VALUE, produces = MediaType.APPLICATION_JSON_VALUE)
    public ResponseEntity<Customer> addCustomer(@RequestBody Customer customer) {
        Customer result = customerRepository.save(customer);
        return new ResponseEntity<>(result, HttpStatus.CREATED);
    }
}