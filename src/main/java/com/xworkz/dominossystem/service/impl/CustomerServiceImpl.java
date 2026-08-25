package com.xworkz.dominossystem.service.impl;

import com.xworkz.dominossystem.dao.CustomerDao;
import com.xworkz.dominossystem.dao.impl.CustomerDaoImpl;
import com.xworkz.dominossystem.dto.CustomerDto;
import com.xworkz.dominossystem.entity.CustomerEntity;
import com.xworkz.dominossystem.service.CustomerService;

public class CustomerServiceImpl implements CustomerService {

    CustomerEntity entity= new CustomerEntity();
    CustomerDao customerDao = new CustomerDaoImpl();

    @Override
    public boolean saveCustomer(CustomerDto dto) {

    entity.setId(dto.getId());
    entity.setCustomerName(dto.getCustomerName());
    entity.setEmail(dto.getEmail());
    entity.setAddress(dto.getAddress());
    entity.setOrderedFood(dto.getOrderedFood());
    entity.setPhoneNumber(dto.getPhoneNumber());
    entity.setAmount(dto.getAmount());

        return  customerDao.saveCustomer(entity);
    }
}
