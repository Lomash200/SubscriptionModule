package com.ministream.backend.entity;

import jakarta.persistence.*;
import lombok.Data;
import lombok.NoArgsConstructor;
import lombok.AllArgsConstructor;

import java.time.LocalDate;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Entity
@Table(name = "user_subscriptions")
public class UserSubscription {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @ManyToOne // Ek User ki multiple subscriptions ho sakti hain (history)
    @JoinColumn(name = "user_id", nullable = false)
    private User user;

    @ManyToOne // Ek Plan ko multiple log le sakte hain
    @JoinColumn(name = "plan_id", nullable = false)
    private SubscriptionPlan plan;

    @Column(nullable = false)
    private LocalDate startDate;

    @Column(nullable = false)
    private LocalDate endDate;

    @Enumerated(EnumType.STRING) // 'ACTIVE', 'EXPIRED', 'CANCELLED'
    @Column(nullable = false)
    private SubscriptionStatus status;

    // Humein ek Enum 'SubscriptionStatus' bhi banana padega
}