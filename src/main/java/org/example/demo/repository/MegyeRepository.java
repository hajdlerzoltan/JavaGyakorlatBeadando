package org.example.demo.repository;

import org.example.demo.entity.Megye;
import org.springframework.data.jpa.repository.JpaRepository;

public interface MegyeRepository extends JpaRepository<Megye, Integer> {
}