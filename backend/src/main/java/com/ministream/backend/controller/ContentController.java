package com.ministream.backend.controller;

import com.ministream.backend.dto.MessageResponse;
import com.ministream.backend.entity.Content; // <<< YEH DEKHO, AB HUM CONTENT ENTITY USE KAR RAHE HAIN
import com.ministream.backend.entity.User;
import com.ministream.backend.repository.UserRepository;
import com.ministream.backend.service.ContentService;
import com.ministream.backend.service.UserSubscriptionService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.security.Principal;
import java.util.List; // <<< YEH BHI ZAROORI HAI

@RestController
@RequestMapping("/api/content")
public class ContentController {

    @Autowired
    private ContentService contentService;

    @Autowired
    private UserSubscriptionService subscriptionService;

    @Autowired
    private UserRepository userRepository;

    /**
     * Endpoint 1: Premium Content (Ab Asli Mein Protected)
     */
    @GetMapping("/premium")
    public ResponseEntity<?> getPremiumContent(Principal principal) {

        String userEmail = principal.getName();
        User user = userRepository.findByEmail(userEmail)
                .orElseThrow(() -> new UsernameNotFoundException("User not found"));

        boolean isSubscribed = subscriptionService.isUserSubscribed(user);

        if (isSubscribed) {
            // --- YEH LINE BADAL GAYI HAI ---
            // Ab hum text nahi, balki DB se premium content ki list bhej rahe hain
            List<Content> premiumContent = contentService.getPremiumContent();
            return ResponseEntity.ok(premiumContent);
        } else {
            return ResponseEntity
                    .status(HttpStatus.FORBIDDEN)
                    .body(new MessageResponse("Error: You must have an active subscription to see this."));
        }
    }

    /**
     * Endpoint 2: Free Content (Yeh waisa hi hai, public)
     */
    @GetMapping("/free")
    public ResponseEntity<List<Content>> getFreeContent() {
        // --- YEH LINE BHI BADAL GAYI HAI ---
        // Ab hum text nahi, balki DB se free content ki list bhej rahe hain
        List<Content> freeContent = contentService.getFreeContent();
        return ResponseEntity.ok(freeContent);
    }
}