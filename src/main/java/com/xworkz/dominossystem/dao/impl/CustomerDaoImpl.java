package com.xworkz.dominossystem.dao.impl;

import com.xworkz.dominossystem.dao.CustomerDao;
import com.xworkz.dominossystem.dto.CustomerDto;
import com.xworkz.dominossystem.entity.CustomerEntity;

import javax.persistence.EntityManager;
import javax.persistence.Persistence;

public class CustomerDaoImpl implements CustomerDao {

    @Override
    public boolean saveCustomer(CustomerEntity entity) {

        /*System.out.println("Customer  id : "+entity.getId());
        System.out.println(" Customer name  : "+entity.getCustomerName());
        System.out.println("Customer Phone number : "+entity.getPhoneNumber());
        System.out.println("Customer email "+entity.getEmail());
        System.out.println("Customer Address: "+entity.getAddress());
        System.out.println("Ordered Food : "+entity.getOrderedFood());
        System.out.println("Price : "+entity.getAmount());*/


       EntityManager entityManager= Persistence.createEntityManagerFactory("com.xworkz").createEntityManager();
       entityManager.getTransaction().begin();
       entityManager.persist(entity);
       entityManager.getTransaction().commit();
       entityManager.close();

        return true;

    }
}
