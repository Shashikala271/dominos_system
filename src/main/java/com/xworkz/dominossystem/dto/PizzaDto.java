package com.xworkz.dominossystem.dto;


import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class PizzaDto {

    private  int id;
    private String name;
    private double cost;
    private String category;
    private int size;
}
