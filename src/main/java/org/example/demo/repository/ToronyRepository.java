package org.example.demo.repository;

import org.example.demo.entity.Torony;
import org.springframework.data.jpa.repository.JpaRepository;

public interface ToronyRepository extends JpaRepository<Torony, Integer> {
}