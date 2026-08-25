package com.xworkz.dominossystem.runner;

import com.xworkz.dominossystem.controller.CustomerController;
import com.xworkz.dominossystem.controller.PizzaController;
import com.xworkz.dominossystem.dto.CustomerDto;
import com.xworkz.dominossystem.dto.PizzaDto;

import java.util.Scanner;

public class Runner {

    public static void main(String[] args) {


        Scanner sc= new Scanner(System.in);
        System.out.println("Dominos System");


        CustomerController customerController = new CustomerController();
        CustomerDto customerDto = new CustomerDto();

        PizzaController pizzaController = new PizzaController();
        PizzaDto pizzaDto = new PizzaDto();

        String yesOrNo=null;

        do{

            System.out.println("Press 1 for customer details ");
            System.out.println("Press 2 for pizza details ");
           // System.out.println("Press 3 for ");
            int options=sc.nextInt();

            switch (options){

                case 1:

                        System.out.println("Enter the customer id: ");
                        int id = sc.nextInt();
                        customerDto.setId(id);


                        System.out.println("Enter the Customer name : ");
                        sc.nextLine();
                        String name = sc.nextLine();
                        customerDto.setCustomerName(name);

                        System.out.println("Enter the customer phone number : ");
                        long number = sc.nextLong();
                        customerDto.setPhoneNumber(number);

                        System.out.println("Enter the Customer mail : ");
                        sc.nextLine();
                        String email = sc.nextLine();
                        customerDto.setEmail(email);

                        System.out.println("Enter the customer Ordered food : ");
                        String orderedFood = sc.nextLine();
                        customerDto.setOrderedFood(orderedFood);

                        System.out.println("Enter the price : ");
                        double price = sc.nextDouble();
                        customerDto.setAmount(price);

                        System.out.println("Enter the customer addresss : ");
                        sc.nextLine();
                        String address = sc.nextLine();
                        customerDto.setAddress(address);

                        customerController.saveCustomer(customerDto);

                        break;

                case 2:
                    String yn=null;

                    do {

                        System.out.println("Press 1 to save ");
                        System.out.println("Press 2 to get by Id ");
                        System.out.println("Press 3 to update the cost by id ");
                        System.out.println("Press 4 to delete by Id");
                        System.out.println("Press 5 to update the name by id ");
                        System.out.println("Press 6 to  delete by name ");
                        System.out.println("Press 7 to get all pizza details ");
                        int choice =sc.nextInt();

                        switch (choice) {

                            case 1:

                            System.out.println("Enter the pizza id : ");
                            int pId = sc.nextInt();
                            pizzaDto.setId(pId);

                            System.out.println("Enter the pizza name : ");
                            sc.nextLine();
                            String pName = sc.nextLine();
                            pizzaDto.setName(pName);

                            System.out.println("enter the Pizza Size : ");
                            int size = sc.nextInt();
                            pizzaDto.setSize(size);

                            System.out.println("Enter the Pizza category : ");
                            sc.nextLine();
                            String category = sc.nextLine();
                            pizzaDto.setCategory(category);

                            System.out.println("Enter the Cost : ");
                            double cost = sc.nextDouble();
                            pizzaDto.setCost(cost);

                            pizzaController.savePizza(pizzaDto);

                            break;


                            case 2:
                                System.out.println("Enter the id : ");
                                int id1=sc.nextInt();
                                pizzaController.getPizzaById(id1);
                                break;

                            case 3:
                                System.out.println("Enter the id : ");
                                int id2=sc.nextInt();
                                System.out.println("Enter the cost to be updated : ");
                                double cost1=sc.nextDouble();
                                pizzaController.updateCostById(id2,cost1);
                                break;

                            case 4:
                                System.out.println("Enter the id : ");
                                int id3=sc.nextInt();
                                pizzaController.deleteById(id3);
                                break;

                            case 5:
                                System.out.println("Enter the id : ");
                                int id4=sc.nextInt();
                                System.out.println("Enter the name to be updated : ");
                                String updatedName=sc.nextLine();
                                pizzaController.updateNameById(id4,updatedName);
                                break;

                            case 6:
                                System.out.println("Enter the name: ");
                                sc.nextLine();
                                String name1=sc.nextLine();
                                pizzaController.deleteByName(name1);
                                break;

                            case 7:
                                System.out.println("All details");
                               pizzaController.getAllPizzaDetials();
                                break;

                            default:
                                System.out.println("Provide the valid option!!!");
                                break;

                        }
                        System.out.println("Do u wanna continuee ?? yes or no");
                        yn=sc.next();
                    }while (yn.equalsIgnoreCase("yes"));

                case 3:
                    System.out.println(" ");
                    break;

                default:
                    System.out.println("Please provide valid optionsss");
                    break;

            }

            System.out.println("Do u wanna continueee  ? yes or No");
            yesOrNo=sc.next();
        }while (yesOrNo.equalsIgnoreCase("yes"));


    }
}
