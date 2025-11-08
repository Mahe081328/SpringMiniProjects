package com.example.project1.repo;

import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;
import com.example.project1.model.ReviewData;

public interface ReviewRepo extends JpaRepository<ReviewData, String>{
    Optional<ReviewData> findTopByOrderByClientIdDesc();
}
