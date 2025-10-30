package com.example.uber.ReviewService.entity;


import jakarta.persistence.Column;
import jakarta.persistence.Entity;

@Entity
public class User extends BaseEntity {

    @Column(nullable = false)
    private String userName;

}
