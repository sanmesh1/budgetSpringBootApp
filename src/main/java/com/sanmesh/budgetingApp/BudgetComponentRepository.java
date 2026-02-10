package com.sanmesh.budgetingApp;

import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface BudgetComponentRepository extends JpaRepository<BudgetComponent, Long> {
    List<BudgetComponent> findByUsername(String username);
    void deleteByUsernameAndCategory(String username, String category);
}
