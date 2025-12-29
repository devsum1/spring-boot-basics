package com.example.uber.ReviewService.entity;


import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.ManyToMany;

import java.util.List;

@Entity
public class User extends BaseEntity {

    @Column(nullable = false)
    private String userName;

    // without mappedBy spring can't decide the owning side
    // and an extra join table is created
    @ManyToMany(mappedBy = "users")
    private List<Location> locations;

}
