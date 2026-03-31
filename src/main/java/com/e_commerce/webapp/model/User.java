package com.e_commerce.webapp.model;


import com.e_commerce.webapp.security.Role;
import jakarta.persistence.*;
import lombok.Data;


import java.time.LocalDateTime;

@Entity
@Data
@Table(name = "users")
public class User {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    private String name;
    private String  email;
    private String passwordHash;
    @Enumerated(EnumType.STRING)
    private Role role;
    private LocalDateTime created_at;

    @PrePersist
    protected void onCreate(){
        this.created_at = LocalDateTime.now();
    }


}
