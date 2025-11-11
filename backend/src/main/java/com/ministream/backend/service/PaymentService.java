package com.ministream.backend.service;

import com.ministream.backend.entity.SubscriptionPlan;
import com.ministream.backend.entity.User;
import com.ministream.backend.repository.SubscriptionPlanRepository;
import com.razorpay.Order;
import com.razorpay.RazorpayClient;
import com.razorpay.RazorpayException;
import com.razorpay.Utils; // <<< NAYA IMPORT
import org.json.JSONObject;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value; // <<< NAYA IMPORT
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class PaymentService {

    @Autowired
    private RazorpayClient razorpayClient; // Hamara config bean

    @Autowired
    private SubscriptionPlanRepository planRepository;

    // --- YEH NAYA INJECTION ADD HUA HAI ---
    @Autowired
    private UserSubscriptionService subscriptionService;

    // --- YEH NAYA FIELD ADD HUA HAI ---
    @Value("${razorpay.key.secret}")
    private String razorpayKeySecret;

    // Function 1: Saare plans fetch karna (Yeh waisa hi hai)
    public List<SubscriptionPlan> getAllPlans() {
        return planRepository.findAll();
    }

    // Function 2: Razorpay Order Create Karna (Yeh waisa hi hai)
    public String createOrder(Long planId, User user) throws RazorpayException {

        SubscriptionPlan plan = planRepository.findById(planId)
                .orElseThrow(() -> new RuntimeException("Plan not found"));

        JSONObject orderRequest = new JSONObject();
        long amountInPaisa = (long) (plan.getPrice() * 100);

        orderRequest.put("amount", amountInPaisa);
        orderRequest.put("currency", "INR");
        orderRequest.put("receipt", "receipt_order_" + user.getEmail());

        Order razorpayOrder = razorpayClient.orders.create(orderRequest);

        return razorpayOrder.get("id");
    }

    // --- YEH NAYA METHOD ADD HUA HAI ---
    /**
     * Payment ko verify karta hai aur successful hone par subscription create karta hai.
     */
    public boolean verifyPayment(String razorpayOrderId, String razorpayPaymentId,
                                 String razorpaySignature, Long planId, User user) {

        try {
            JSONObject attributes = new JSONObject();
            attributes.put("razorpay_order_id", razorpayOrderId);
            attributes.put("razorpay_payment_id", razorpayPaymentId);
            attributes.put("razorpay_signature", razorpaySignature);

            boolean isSignatureValid = Utils.verifyPaymentSignature(attributes, razorpayKeySecret);

            if (isSignatureValid) {
                subscriptionService.createSubscription(user, planId);
                return true;
            } else {
                return false;
            }

        } catch (Exception e) {
            System.err.println("Payment verification failed: " + e.getMessage());
            return false;
        }
    }

}