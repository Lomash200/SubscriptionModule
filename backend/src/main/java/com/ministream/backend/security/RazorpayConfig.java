package com.ministream.backend.security; // Ya 'com.ministream.backend.config'

import com.razorpay.RazorpayClient;
import com.razorpay.RazorpayException;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class RazorpayConfig {

    @Value("${razorpay.key.id}")
    private String razorpayKeyId;

    @Value("${razorpay.key.secret}")
    private String razorpayKeySecret;

    @Bean
    public RazorpayClient razorpayClient() throws RazorpayException {

        // --- YEH NAYI LINE ADD KI HAI DEBUGGING KE LIYE ---
        System.out.println(">>> Loading Razorpay Keys <<<");
        System.out.println("Key ID: " + razorpayKeyId);
        System.out.println("Key Secret: " + (razorpayKeySecret != null ? "******" : "NULL")); // Secret ko print nahi karte

        if (razorpayKeyId == null || razorpayKeySecret == null) {
            System.out.println("!!! ERROR: RAZORPAY KEYS ARE NULL. CHECK application.properties !!!");
        }
        // --- DEBUGGING CODE END ---

        return new RazorpayClient(razorpayKeyId, razorpayKeySecret);
    }
}