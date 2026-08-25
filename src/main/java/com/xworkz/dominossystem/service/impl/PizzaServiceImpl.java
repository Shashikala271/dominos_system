package com.xworkz.dominossystem.service.impl;

import com.xworkz.dominossystem.dao.PizzaDao;
import com.xworkz.dominossystem.dao.impl.PizzaDaoImpl;
import com.xworkz.dominossystem.dto.PizzaDto;
import com.xworkz.dominossystem.entity.PizzaEntity;
import com.xworkz.dominossystem.service.PizzaService;

import java.util.Collections;
import java.util.List;

public class PizzaServiceImpl implements PizzaService {

    PizzaEntity entity = new PizzaEntity();
    PizzaDao pizzaDao = new PizzaDaoImpl();
    @Override
    public boolean savePizza(PizzaDto dto) {

//        entity.setId(dto.getId());
        entity.setName(dto.getName());
        entity.setSize(dto.getSize());
        entity.setCategory(dto.getCategory());
        entity.setCost(dto.getCost());

        return  pizzaDao.savePizza(entity);
    }

    @Override
    public PizzaEntity getPizzaById(int id) {

        return  pizzaDao.getPizzaById(id);
    }

    @Override
    public boolean updateCostById(int id, double cost) {
        return pizzaDao.updateCostById(id, cost);
    }

    @Override
    public boolean deleteById(int id) {
        return  pizzaDao.deleteById(id);
    }

    @Override
    public boolean updateNameById(int id, String name) {
        return pizzaDao.updateNameById(id,name);
    }

    @Override
    public boolean deleteByName(String name) {
        return pizzaDao.deleteByName(name);
    }

    @Override
    public List<PizzaEntity> getAllPizzaDetials() {
        return pizzaDao.getAllPizzaDetials();
    }
}
