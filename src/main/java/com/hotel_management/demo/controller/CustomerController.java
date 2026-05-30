package com.hotel_management.demo.controller;

import com.hotel_management.demo.model.Customer;
import com.hotel_management.demo.service.CustomerService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Optional;

@RestController
@RequestMapping("/customer")
public class CustomerController {

    @Autowired
    private CustomerService customerService;

    @GetMapping()
    public ResponseEntity<List<Customer>> getAllCustomer(){
        List<Customer> customers = customerService.getAllCustomer();
        return ResponseEntity.ok(customers);
    }
    @GetMapping("/{id}")
    public ResponseEntity<Optional<Customer>> getCustomerById(@PathVariable Integer id){
        Optional<Customer> customer = customerService.getCustomerById(id);
        return ResponseEntity.ok(customer);

    }
    @PostMapping
    public ResponseEntity<String> createNewUser(@RequestBody Customer customer){
        String res=customerService.createNewUser(customer);
        return ResponseEntity.status(HttpStatus.CREATED).body(res);

    }
    @DeleteMapping("/{id}")
    public ResponseEntity<String> deleteCustomer(@PathVariable Integer id){
        String res=customerService.deleteCustomer(id);
        return ResponseEntity.status(HttpStatus.ACCEPTED).body(res);
    }
    @PutMapping
    public ResponseEntity<String> update(@RequestBody Customer customer){
        String res=customerService.update(customer);
        return ResponseEntity.status(HttpStatus.ACCEPTED).body(res);
    }


}
