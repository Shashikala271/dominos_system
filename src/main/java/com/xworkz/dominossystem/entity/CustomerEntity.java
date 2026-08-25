package com.xworkz.dominossystem.entity;

import lombok.*;

import javax.persistence.*;
import java.util.Stack;


@NoArgsConstructor
@AllArgsConstructor
@ToString
@EqualsAndHashCode
@Getter
@Setter
@Table(name = "customer_table")
@Entity
public class CustomerEntity {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "customer_id")
    private int id;

    @Column(name = "customer_name")
    private String  customerName;

    @Column(name = "ordered_food")
    private String orderedFood;

    @Column(name = "amount")
    private double amount;

    @Column(name = "phone_number")
    private long phoneNumber;

    @Column(name = "customer_email")
    private String email;

    @Column(name = "customer_address")
    private String address;
}
