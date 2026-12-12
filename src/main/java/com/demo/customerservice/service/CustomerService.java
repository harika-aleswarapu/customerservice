package com.demo.customerservice.service;

import java.time.LocalDateTime;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;

import com.demo.customerservice.dto.CustomerRegisterDto;
import com.demo.customerservice.dto.ResponseStructure;
import com.demo.customerservice.entity.Customer;
import com.demo.customerservice.exception.CustomerNotFoundException;
import com.demo.customerservice.repository.CustomerRepository;

@Service
public class CustomerService {

    @Autowired
    private CustomerRepository cr;

    // Register Customer
    public ResponseStructure<Customer> registerNewCustomer(CustomerRegisterDto dto) {

        Customer customer = new Customer();

        customer.setName(dto.getName());
        customer.setEmail(dto.getEmail());
        customer.setPhone(dto.getPhone());
        customer.setWallet(0);
        customer.setCreatedAt(LocalDateTime.now());
        customer.setUpdatedAt(LocalDateTime.now());

        Customer savedCustomer = cr.save(customer);

        ResponseStructure<Customer> rs = new ResponseStructure<>();

        rs.setStatusCode(HttpStatus.CREATED.value());
        rs.setMessage("Customer Registered Successfully");
        rs.setData(savedCustomer);

        return rs;
    }

    // Get Customer By Id
    public ResponseStructure<Customer> getCustomerById(int id) {

        Customer customer = cr.findById(id)
                .orElseThrow(() -> new CustomerNotFoundException());

        ResponseStructure<Customer> rs = new ResponseStructure<>();

        rs.setStatusCode(HttpStatus.OK.value());
        rs.setMessage("Customer Found Successfully");
        rs.setData(customer);

        return rs;
    }

    // Delete Customer By Id
    public ResponseStructure<String> deleteCustomerById(int id) {

        Customer customer = cr.findById(id)
                .orElseThrow(() -> new CustomerNotFoundException());

        cr.delete(customer);

        ResponseStructure<String> rs = new ResponseStructure<>();

        rs.setStatusCode(HttpStatus.OK.value());
        rs.setMessage("Customer Deleted Successfully");
        rs.setData("Customer Deleted");

        return rs;
    }

}