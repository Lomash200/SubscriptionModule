package com.ministream.backend.repository;

import com.ministream.backend.entity.SubscriptionStatus;
import com.ministream.backend.entity.User;
import com.ministream.backend.entity.UserSubscription;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;

public interface UserSubscriptionRepository extends JpaRepository<UserSubscription, Long> {

    // Yeh hamara sabse important function hoga.
    // Yeh check karega ki ek user ki koi "ACTIVE" subscription hai ya nahi.
    Optional<UserSubscription> findByUserAndStatus(User user, SubscriptionStatus status);
}