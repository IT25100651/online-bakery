package com.onlinebakery.bakery.repository;

import com.onlinebakery.bakery.entity.User;
import org.springframework.data.jpa.repository.JpaRepository;

public interface UserRepository extends JpaRepository<User, Long> {

    User findByEmail(String email);
}