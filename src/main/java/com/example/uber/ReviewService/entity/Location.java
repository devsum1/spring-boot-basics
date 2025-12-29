package com.example.uber.ReviewService.entity;


import jakarta.persistence.Entity;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.JoinTable;
import jakarta.persistence.ManyToMany;

import java.util.List;

@Entity
public class Location extends BaseEntity {

    private String name;

    private String city;

    private String country;

    private String pinCode;

    @ManyToMany()
    @JoinTable()
    private List<User> users;
}

//joinColumns = @JoinColumn(name = "id"),
//inverseJoinColumns = @JoinColumn(name = "id")