package com.ministream.backend.entity;

import jakarta.persistence.*;
import lombok.Data;
import lombok.NoArgsConstructor;
import lombok.AllArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Entity
@Table(name = "subscription_plans")
public class SubscriptionPlan {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false, unique = true)
    private String name; // e.g., "Monthly", "Yearly"

    @Column(nullable = false)
    private Double price; // e.g., 99.0, 999.0

    @Column(nullable = false)
    private Integer durationInDays; // e.g., 30, 365
}