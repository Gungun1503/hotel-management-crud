package com.hotel_management.demo.service;

import com.hotel_management.demo.model.Customer;
import com.hotel_management.demo.repository.CustomerRepo;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class CustomerService {

    @Autowired
    private CustomerRepo customerRepo;

    public List<Customer> getAllCustomer() {
        return customerRepo.findAll();
    }

    public Optional<Customer> getCustomerById(Integer id) {
        return  customerRepo.findById(id);

    }

    public String createNewUser(Customer customer) {
        customerRepo.save(customer);
        return "Customer created successfully";
    }

    public String deleteCustomer(Integer id) {
        customerRepo.deleteById(id);
        return "Customer deleted Successfully";
    }

    public String update(Customer customer) {
        Integer up_id = customer.getCustomer_id();
        Customer oldCustomer = customerRepo.findById(up_id).get();
        oldCustomer.setAge(customer.getAge());
        oldCustomer.setCustomer_name(customer.getCustomer_name());
        oldCustomer.setContact(customer.getContact());
        oldCustomer.setRoom_id(customer.getRoom_id());
        customerRepo.save(oldCustomer);
        return "Customer is Updated";
    }
}
