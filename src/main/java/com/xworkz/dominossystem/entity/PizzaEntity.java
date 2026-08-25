package com.xworkz.dominossystem.entity;


import lombok.*;

import javax.persistence.*;

@Entity
@Data
@NoArgsConstructor
@AllArgsConstructor
@Table(name = "pizza_table")
public class PizzaEntity {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "pizza_id")
    private  int id;

    @Column(name = "pizza_name")
    private String name;

    @Column(name = "pizza_cost")
    private double cost;

    @Column(name = "pizza_category")
    private String category;

    @Column(name = "pizza_size")
    private int size;
}
