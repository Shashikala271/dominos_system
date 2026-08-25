package com.xworkz.dominossystem.dto;


import lombok.*;

@Setter
@Getter
@EqualsAndHashCode
@ToString
@NoArgsConstructor
@AllArgsConstructor
public class CustomerDto {

    private int id;
    private String  customerName;
    private String orderedFood;
    private double amount;
    private long phoneNumber;
    private String email;
    private String address;

}
