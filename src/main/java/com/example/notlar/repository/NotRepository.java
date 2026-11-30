package com.example.notlar.repository;

import com.example.notlar.model.Not;
import org.springframework.data.jpa.repository.JpaRepository;

/** Veri erisim katmani: save, findAll, findById, deleteById hazir gelir. */
public interface NotRepository extends JpaRepository<Not, Long> {
}
