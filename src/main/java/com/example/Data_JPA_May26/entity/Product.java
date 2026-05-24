package com.example.Data_JPA_May26.entity;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import jakarta.persistence.*;
import lombok.Data;

@Entity
@Table(name= "products")
@Data
public class Product { //table name
 @Id
 @GeneratedValue(strategy = GenerationType.IDENTITY)
 private int id;
 @Column(name="product_name",nullable = false,unique=true)
 private String name; //column name of Table
 private int price;

    //Join Column = Child Entity, Owner of the relationship
    @JsonIgnoreProperties("products")
    @ManyToOne(cascade = CascadeType.PERSIST)
    @JoinColumn(name = "category_id")
    private Category category;

}
