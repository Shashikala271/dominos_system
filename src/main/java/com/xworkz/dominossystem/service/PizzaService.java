package com.xworkz.dominossystem.service;

import com.xworkz.dominossystem.dto.PizzaDto;
import com.xworkz.dominossystem.entity.PizzaEntity;

import java.util.List;

public interface PizzaService {

    public  boolean savePizza(PizzaDto dto);

    public PizzaEntity getPizzaById(int id);

    public  boolean updateCostById(int id, double cost);

    public  boolean deleteById(int id);

    public  boolean updateNameById(int id, String name);

    public  boolean deleteByName(String name);

    public List<PizzaEntity> getAllPizzaDetials();
}
