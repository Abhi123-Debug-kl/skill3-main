package com.inventory.exam;

import com.inventory.exam.entity.Product;
import com.inventory.exam.repository.ProductRepository;
import com.inventory.exam.service.ProductService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

@SpringBootApplication
public class ExamApplication implements CommandLineRunner {

    @Autowired
    ProductRepository repo;

    @Autowired
    ProductService service;

    public static void main(String[] args) {
        SpringApplication.run(ExamApplication.class, args);
    }

    @Override
    public void run(String... args){

        repo.save(new Product("Laptop","Electronics",600,10));
        repo.save(new Product("Mouse","Electronics",20,50));
        repo.save(new Product("Keyboard","Electronics",30,40));
        repo.save(new Product("Shoes","Fashion",120,15));
        repo.save(new Product("Shirt","Fashion",80,25));
        repo.save(new Product("Book","Education",15,100));
        repo.save(new Product("Pen","Education",5,200));
        repo.save(new Product("Bag","Fashion",90,18));

        service.priceAsc().forEach(p->System.out.println(p.getName()+" "+p.getPrice()));

    }
}