package com.example.project1.repo;

import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;
import com.example.project1.model.ClientData;

public interface ClientRepo extends JpaRepository<ClientData, String>{
    Optional<ClientData> findTopByOrderByClientIdDesc();
}
