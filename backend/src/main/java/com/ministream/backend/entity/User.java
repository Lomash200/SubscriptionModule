package com.ministream.backend.entity;

import jakarta.persistence.*;
import lombok.Data;
import lombok.NoArgsConstructor;
import lombok.AllArgsConstructor;

import java.time.LocalDateTime;

@Data // Yeh Lombok se getters, setters, toString() sab bana dega
@NoArgsConstructor // Default constructor
@AllArgsConstructor // Saare fields wala constructor
@Entity // Isse JPA ko pata chalta hai ki yeh ek table hai
@Table(name = "users") // Table ka naam 'users' rakhte hain (kyunki 'user' MySQL mein keyword hota hai)
public class User {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false, unique = true)
    private String email;

    @Column(nullable = false)
    private String password; // Isko hum encrypt karke save karenge (baad mein)

    private String role; // Jaise "ROLE_USER" ya "ROLE_ADMIN"

    @Column(name = "created_at", updatable = false)
    @Temporal(TemporalType.TIMESTAMP)
    private LocalDateTime createdAt = LocalDateTime.now();
}