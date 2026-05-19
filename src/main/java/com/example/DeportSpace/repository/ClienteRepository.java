package com.example.DeportSpace.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.example.DeportSpace.model.Cliente;

public interface ClienteRepository extends JpaRepository<Cliente, Long> {
    boolean existsByRun(String run);

}
