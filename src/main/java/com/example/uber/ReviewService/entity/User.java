package com.example.uber.ReviewService.entity;


import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.ManyToMany;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import org.springframework.security.core.GrantedAuthority;
import org.springframework.security.core.userdetails.UserDetails;

import java.util.Collection;
import java.util.List;

@Entity
@AllArgsConstructor
@NoArgsConstructor
@Getter
@Setter
//we have to implement UserDetails because loadUserByUsername expects Spring UserDetails type
public class User extends BaseEntity implements UserDetails {

    @Column(nullable = false,name = "username")
    private String username;

    @Column(nullable = false,name = "password")
    private String password;

    @Override
    public Collection<? extends GrantedAuthority> getAuthorities() {
        return List.of();
    }

//    // without mappedBy spring can't decide the owning side
//    // and an extra join table is created
//    @ManyToMany(mappedBy = "users")
//    private List<Location> locations;

}
