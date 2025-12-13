package com.sweetshop.sweet_shop_backend.repo;

import com.sweetshop.sweet_shop_backend.model.User;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;

public interface UserRepository extends JpaRepository<User, Long> {
    Optional<User> findByEmail(String email);
}
