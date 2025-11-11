package com.ministream.backend.repository;

import com.ministream.backend.entity.SubscriptionPlan;
import org.springframework.data.jpa.repository.JpaRepository;

// Ismein abhi koi custom function ki zaroorat nahi hai.
// JpaRepository humein CRUD (Create, Read, Update, Delete)
// functions (jaise findAll(), findById()) free mein de deta hai.
public interface SubscriptionPlanRepository extends JpaRepository<SubscriptionPlan, Long> {
}