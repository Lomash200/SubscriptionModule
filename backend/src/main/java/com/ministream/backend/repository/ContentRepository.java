package com.ministream.backend.repository;
import java.util.List;
import com.ministream.backend.entity.Content;
import org.springframework.data.jpa.repository.JpaRepository;

public interface ContentRepository extends JpaRepository<Content, Long> {

    // --- YEH NAYI LINE ADD KARO ---
    // Yeh function automatically "SELECT * FROM content WHERE is_premium = ?"
    // waali query bana lega.
    List<Content> findByIsPremium(boolean isPremium);
}