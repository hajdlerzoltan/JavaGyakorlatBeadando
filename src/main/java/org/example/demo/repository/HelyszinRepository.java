package org.example.demo.repository;

import org.example.demo.entity.Helyszin;
import org.springframework.data.jpa.repository.JpaRepository;

public interface HelyszinRepository extends JpaRepository<Helyszin, Integer> {
}