package com.ministream.backend.controller;

import com.ministream.backend.dto.MessageResponse;
import com.ministream.backend.entity.SubscriptionPlan;
import com.ministream.backend.entity.User;
import com.ministream.backend.repository.UserRepository;
import com.ministream.backend.service.PaymentService;
import com.razorpay.RazorpayException;
import com.ministream.backend.service.UserSubscriptionService; // <<< YEH IMPORT ADD HUA HAI
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.web.bind.annotation.*;

import java.security.Principal;
import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/api/payment")
public class PaymentController {

    @Autowired
    private PaymentService paymentService;

    @Autowired
    private UserRepository userRepository;

    // --- YEH NAYA INJECTION ADD HUA HAI ---
    @Autowired
    private UserSubscriptionService subscriptionService;

    /**
     * Endpoint 1: Saare available plans fetch karna
     */
    @GetMapping("/plans")
    public ResponseEntity<List<SubscriptionPlan>> getAllPlans() {
        List<SubscriptionPlan> plans = paymentService.getAllPlans();
        return ResponseEntity.ok(plans);
    }

    /**
     * Endpoint 2: Naya payment order create karna
     */
    @PostMapping("/create-order")
    public ResponseEntity<?> createOrder(@RequestBody Map<String, Long> request, Principal principal) {

        String userEmail = principal.getName();
        User user = userRepository.findByEmail(userEmail)
                .orElseThrow(() -> new UsernameNotFoundException("User not found"));

        Long planId = request.get("planId");
        if (planId == null) {
            return ResponseEntity.badRequest().body(new MessageResponse("Error: planId is required"));
        }

        try {
            String orderId = paymentService.createOrder(planId, user);
            return ResponseEntity.ok(Map.of("orderId", orderId));

        } catch (RazorpayException e) {
            return ResponseEntity
                    .status(500)
                    .body(new MessageResponse("Razorpay Error: " + e.getMessage()));
        }catch (RuntimeException e) {
            return ResponseEntity.badRequest().body(new MessageResponse(e.getMessage())); // e.g., "Plan not found"
        }
    }

    /**
     * Endpoint 3: Payment ko verify karna (Asli wala)
     */
    @PostMapping("/verify")
    public ResponseEntity<?> verifyPayment(@RequestBody Map<String, String> request, Principal principal) {

        String orderId = request.get("razorpay_order_id");
        String paymentId = request.get("razorpay_payment_id");
        String signature = request.get("razorpay_signature");
        Long planId;

        try {
            planId = Long.parseLong(request.get("planId"));
        } catch (Exception e) {
            return ResponseEntity.badRequest().body(new MessageResponse("Error: Invalid or missing planId"));
        }

        String userEmail = principal.getName();
        User user = userRepository.findByEmail(userEmail)
                .orElseThrow(() -> new UsernameNotFoundException("User not found"));

        boolean isVerified = paymentService.verifyPayment(orderId, paymentId, signature, planId, user);

        if (isVerified) {
            return ResponseEntity.ok(new MessageResponse("Payment successful, subscription activated!"));
        } else {
            return ResponseEntity.status(400).body(new MessageResponse("Payment verification failed"));
        }
    }

    // --- YEH NAYA DUMMY ENDPOINT ADD HO GAYA HAI ---

    /**
     * Endpoint 4: Dummy Subscription (Testing ke liye)
     * Yeh bina payment ke subscription activate kar dega.
     */
    @PostMapping("/create-dummy-subscription")
    public ResponseEntity<?> createDummySubscription(@RequestBody Map<String, Long> request, Principal principal) {

        Long planId = request.get("planId");
        if (planId == null) {
            return ResponseEntity.badRequest().body(new MessageResponse("Error: planId is required"));
        }

        String userEmail = principal.getName();
        User user = userRepository.findByEmail(userEmail)
                .orElseThrow(() -> new UsernameNotFoundException("User not found"));

        try {
            // Seedha UserSubscriptionService ko call karo
            subscriptionService.createSubscription(user, planId);
            return ResponseEntity.ok(new MessageResponse("Dummy subscription activated!"));
        } catch (Exception e) {
            return ResponseEntity.status(500).body(new MessageResponse(e.getMessage()));
        }
    }
}