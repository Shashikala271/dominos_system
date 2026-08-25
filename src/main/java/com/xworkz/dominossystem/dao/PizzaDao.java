package com.xworkz.dominossystem.dao;

import com.xworkz.dominossystem.entity.PizzaEntity;

import java.util.List;

public interface PizzaDao {

    public  boolean savePizza(PizzaEntity entity);

    public  PizzaEntity getPizzaById(int id);

    public  boolean updateCostById(int id, double cost);

    public boolean deleteById(int id);

    public  boolean updateNameById(int id, String name);

    public boolean deleteByName(String name);

    public List<PizzaEntity> getAllPizzaDetials();
}
