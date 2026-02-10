package com.sanmesh.budgetingApp;

import org.springframework.data.jpa.repository.JpaRepository;

import java.time.LocalDate;
import java.util.List;

public interface BillRepository extends JpaRepository<Bill, Long> {
    List<Bill> findByUsername(String username);
    List<Bill> findByUsernameAndDateBetween(String username, LocalDate start, LocalDate end);
}
