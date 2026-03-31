package com.e_commerce.webapp.model;



import com.e_commerce.webapp.security.Status;
import jakarta.persistence.*;
import lombok.Data;

import java.time.LocalDateTime;

@Data
@Entity
@Table(name = "orders")
public class Order {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @ManyToOne
    @JoinColumn(name = "user_id")
    private User user;

    private Double totalPrice;
    @Enumerated(EnumType.STRING)
    private Status status;


    private LocalDateTime orderPlacedAt;
    @PrePersist
    private void orderPlacedAt(){
        this.orderPlacedAt = LocalDateTime.now();
    }

}
