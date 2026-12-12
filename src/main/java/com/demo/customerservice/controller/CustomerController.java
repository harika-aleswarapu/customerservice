package com.demo.customerservice.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.demo.customerservice.dto.CustomerRegisterDto;
import com.demo.customerservice.dto.ResponseStructure;
import com.demo.customerservice.entity.Customer;
import com.demo.customerservice.service.CustomerService;

import jakarta.validation.Valid;

@RestController
public class CustomerController {

    @Autowired
    private CustomerService customerService;

    @PostMapping("/customer/registercustomer")
    public ResponseStructure<Customer> registerCustomer(@RequestBody @Valid CustomerRegisterDto dto) {
        return customerService.registerNewCustomer(dto);
    }

    @GetMapping("/customer/getcustomerbyid")
    public ResponseStructure<Customer> getCustomerById(@RequestParam int id) {
        return customerService.getCustomerById(id);
    }

    @DeleteMapping("/customer/deletecustomerbyid")
    public ResponseStructure<String> deleteCustomerById(@RequestParam int id) {
        return customerService.deleteCustomerById(id);
    }
}