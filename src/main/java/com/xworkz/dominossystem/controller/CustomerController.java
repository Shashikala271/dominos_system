package com.xworkz.dominossystem.controller;

import com.xworkz.dominossystem.dto.CustomerDto;
import com.xworkz.dominossystem.service.CustomerService;
import com.xworkz.dominossystem.service.impl.CustomerServiceImpl;

public class CustomerController {


    CustomerService customerService = new CustomerServiceImpl();
    public  boolean saveCustomer(CustomerDto dto){
        return customerService.saveCustomer(dto);


    }



}
