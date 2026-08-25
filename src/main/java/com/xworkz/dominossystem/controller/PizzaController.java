package com.xworkz.dominossystem.controller;

import com.xworkz.dominossystem.dto.PizzaDto;
import com.xworkz.dominossystem.entity.PizzaEntity;
import com.xworkz.dominossystem.service.PizzaService;
import com.xworkz.dominossystem.service.impl.PizzaServiceImpl;

import java.util.List;

public class PizzaController {

    PizzaService pizzaService = new PizzaServiceImpl();

    public boolean savePizza(PizzaDto dto){

        return pizzaService.savePizza(dto);
    }

    public void getPizzaById(int id){

        PizzaEntity entity= pizzaService.getPizzaById(id);
        if (entity!=null){
            System.out.println("Id : "+entity.getId());
            System.out.println("Name : "+entity.getName());
            System.out.println("Cost : "+entity.getCost());
            System.out.println("Category : "+entity.getCategory());
            System.out.println("Size : "+entity.getSize());
        }else {
            System.out.println("Entity not foundd!!!");
        }

    }

    public  boolean updateCostById(int id, double cost){

        return pizzaService.updateCostById(id,cost);
    }


    public  boolean deleteById(int id ){

        return  pizzaService.deleteById(id);
    }

    public  boolean updateNameById(int id, String name){

        return  pizzaService.updateNameById(id,name);
    }

    public  boolean deleteByName(String name){
        return  pizzaService.deleteByName(name);

    }

    public List<PizzaEntity> getAllPizzaDetials(){
        List<PizzaEntity> list = pizzaService.getAllPizzaDetials();

        for(PizzaEntity pe:list){

            System.out.println();
            System.out.println("Id : "+pe.getId());
            System.out.println("Name : "+pe.getName());
            System.out.println("Category : "+pe.getCategory());
            System.out.println("Size : "+pe.getSize());
            System.out.println("Cost : "+pe.getCost());

            System.out.println();
        }
        return  list;

    }
}
