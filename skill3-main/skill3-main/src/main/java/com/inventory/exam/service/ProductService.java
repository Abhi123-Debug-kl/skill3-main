package com.inventory.exam.service;

import com.inventory.exam.entity.Product;
import jakarta.persistence.EntityManager;
import jakarta.persistence.PersistenceContext;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class ProductService {

    @PersistenceContext
    private EntityManager entityManager;

    public List<Product> priceAsc(){
        return entityManager.createQuery(
                "FROM Product p ORDER BY p.price ASC",Product.class)
                .getResultList();
    }

    public List<Product> priceDesc(){
        return entityManager.createQuery(
                "FROM Product p ORDER BY p.price DESC",Product.class)
                .getResultList();
    }

    public List<Product> quantityHigh(){
        return entityManager.createQuery(
                "FROM Product p ORDER BY p.quantity DESC",Product.class)
                .getResultList();
    }

}