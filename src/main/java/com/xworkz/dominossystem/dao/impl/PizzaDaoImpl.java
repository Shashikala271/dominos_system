package com.xworkz.dominossystem.dao.impl;

import com.xworkz.dominossystem.dao.PizzaDao;
import com.xworkz.dominossystem.dto.PizzaDto;
import com.xworkz.dominossystem.entity.PizzaEntity;

import javax.persistence.*;
import java.util.Collections;
import java.util.List;

public class PizzaDaoImpl implements PizzaDao {


    @Override
    public boolean savePizza(PizzaEntity entity) {

//        System.out.println("Pizza id : "+entity.getId());
//        System.out.println("Pizza  name : "+entity.getName());
//        System.out.println("Pizza  Category : "+entity.getCategory());
//        System.out.println("Pizza size: "+entity.getSize());
//        System.out.println("Pizza cost : "+entity.getCost());


      EntityManagerFactory entityManagerFactory = Persistence.createEntityManagerFactory("com.xworkz");

      EntityManager entityManager = entityManagerFactory.createEntityManager();

      entityManager.getTransaction().begin();
      entityManager.persist(entity);// merginng the entity with jpa
      entityManager.getTransaction().commit();

      entityManager.close();
      entityManagerFactory.close();

        return true;
    }

    @Override
    public PizzaEntity getPizzaById(int id) {

        EntityManager entityManager = Persistence.createEntityManagerFactory("com.xworkz").createEntityManager();
       PizzaEntity entity= entityManager.find(PizzaEntity.class,id);
        entityManager.close();

        return entity;
    }

    @Override
    public boolean updateCostById(int id, double cost) {

       EntityManager entityManager= Persistence.createEntityManagerFactory("com.xworkz").createEntityManager();
        entityManager.getTransaction().begin();
        PizzaEntity entity = entityManager.find(PizzaEntity.class,id);
        entity.setCost(cost);
        entityManager.getTransaction().commit();
        entityManager.close();
        System.out.println("Cost updated successfullyyy");
        return true;
    }


    @Override
    public boolean deleteById(int id) {


       EntityManager entityManager= Persistence.createEntityManagerFactory("com.xworkz").createEntityManager();
       PizzaEntity entity =entityManager.find(PizzaEntity.class,id);
       entityManager.getTransaction().begin();
       entityManager.remove(entity);
       entityManager.getTransaction().commit();
       entityManager.close();
        System.out.println("Deleted sucessfullyyyy!!!");
       return  true;

    }

    @Override
    public boolean updateNameById(int id, String name) {

        System.out.println("updateNameById method invokeddd");
        EntityManager entityManager =Persistence.createEntityManagerFactory("com.xworkz").createEntityManager();
        entityManager.getTransaction().begin();
        PizzaEntity entity = entityManager.find(PizzaEntity.class,id);
        entityManager.getTransaction().commit();
        entityManager.close();
        return true;
    }

    @Override
    public boolean deleteByName(String name) {

        System.out.println("Delete by name ");
       EntityManager entityManager= Persistence.createEntityManagerFactory("com.xworkz").createEntityManager();
        entityManager.getTransaction().begin();

        //String jpql="delete from PizzaEntity p where name=";
        entityManager.getTransaction().commit();
        entityManager.close();
        return true;
    }

    @Override
    public List<PizzaEntity> getAllPizzaDetials() {

        System.out.println("All pizza details : ");
       EntityManager entityManager = Persistence.createEntityManagerFactory("com.xworkz").createEntityManager();
       //preparing queryy
       String jpql="select p from PizzaEntity p";
       Query query=entityManager.createQuery(jpql);
       //process the prepared queryy
      List<PizzaEntity>list=  query.getResultList();

       return list;
    }
}
