package com.ministream.backend.repository;

import com.ministream.backend.entity.User;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.Optional;

// JpaRepository<EntityKaNaam, PrimaryKeyKaType>
public interface UserRepository extends JpaRepository<User, Long> {

    // Spring Data JPA itna smart hai ki 'findByEmail' naam dekhkar
    // woh khud hi 'SELECT * FROM users WHERE email = ?' waali query bana lega.
    Optional<User> findByEmail(String email);

    // Yeh check karega ki uss email ka user pehle se hai ya nahi
    Boolean existsByEmail(String email);
}