package com.xworkz.dominossystem.dao;

import com.xworkz.dominossystem.dto.CustomerDto;
import com.xworkz.dominossystem.entity.CustomerEntity;

public interface CustomerDao {

    public  boolean saveCustomer(CustomerEntity entity);

}
