package com.onlinebakery.bakery.repository;

import com.onlinebakery.bakery.entity.Cake;
import org.springframework.data.jpa.repository.JpaRepository;

public interface CakeRepository extends JpaRepository<Cake, Long> {
}