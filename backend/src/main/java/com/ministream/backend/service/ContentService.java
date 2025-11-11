package com.ministream.backend.service;

import com.ministream.backend.entity.Content;
import com.ministream.backend.repository.ContentRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class ContentService {

    @Autowired
    private ContentRepository contentRepository;

    /**
     * Sirf FREE content ki list laayega
     */
    public List<Content> getFreeContent() {
        // Humne jo naya method banaya, usse call karo
        return contentRepository.findByIsPremium(false);
    }

    /**
     * Sirf PREMIUM content ki list laayega
     */
    public List<Content> getPremiumContent() {
        // Humne jo naya method banaya, usse call karo
        return contentRepository.findByIsPremium(true);
    }
}