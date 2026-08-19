package com.example.Product.Entity;

import jakarta.persistence.Entity;
import jakarta.persistence.Table;

@Entity
@Table(name = "admin")
public class Admin {
    private int id ;

    private String name;

    private String role;
}
