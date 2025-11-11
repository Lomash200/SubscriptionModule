package com.ministream.backend.service;

import com.ministream.backend.entity.SubscriptionPlan;
import com.ministream.backend.entity.SubscriptionStatus;
import com.ministream.backend.entity.User;
import com.ministream.backend.entity.UserSubscription;
import com.ministream.backend.repository.SubscriptionPlanRepository;
import com.ministream.backend.repository.UserSubscriptionRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.time.LocalDate;
import java.util.Optional;

@Service
public class UserSubscriptionService {

    @Autowired
    private UserSubscriptionRepository subscriptionRepository;

    @Autowired
    private SubscriptionPlanRepository planRepository;

    /**
     * Yeh hai main logic. Jab payment verify ho jaayega, tab yeh method call hoga.
     */
    public void createSubscription(User user, Long planId) {
        // 1. Plan ki details DB se nikalo
        SubscriptionPlan plan = planRepository.findById(planId)
                .orElseThrow(() -> new RuntimeException("Plan not found"));

        // 2. Ek nayi UserSubscription entry banao
        UserSubscription subscription = new UserSubscription();
        subscription.setUser(user);
        subscription.setPlan(plan);
        subscription.setStartDate(LocalDate.now());

        // 3. End date calculate karo (aaj + plan ke din)
        LocalDate endDate = LocalDate.now().plusDays(plan.getDurationInDays());
        subscription.setEndDate(endDate);

        // 4. Status ko "ACTIVE" set karo
        subscription.setStatus(SubscriptionStatus.ACTIVE);

        // 5. DB mein save kar do
        subscriptionRepository.save(subscription);
    }

    /**
     * Yeh method check karega ki user ka subscription active hai ya nahi.
     * Hum isse ContentController mein use karenge.
     */
    public boolean isUserSubscribed(User user) {
        // 1. User ki ACTIVE subscription dhoondo
        Optional<UserSubscription> activeSubscription = subscriptionRepository
                .findByUserAndStatus(user, SubscriptionStatus.ACTIVE);

        // 2. Check karo ki subscription exist karti hai
        if (activeSubscription.isEmpty()) {
            return false; // Koi active subscription nahi mili
        }

        // 3. (Extra check) Check karo ki subscription expire toh nahi ho gayi
        UserSubscription sub = activeSubscription.get();
        if (sub.getEndDate().isBefore(LocalDate.now())) {
            // Agar expire ho gayi hai, toh DB mein status update kar do
            sub.setStatus(SubscriptionStatus.EXPIRED);
            subscriptionRepository.save(sub);
            return false; // Expire ho chuki hai
        }

        return true; // Haan bhai, user subscribed hai
    }
}