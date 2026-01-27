package com.project.infrastructure.repository;

import com.project.infrastructure.model.SalaryHistory;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.JpaSpecificationExecutor;
import org.springframework.stereotype.Repository;

@Repository
public interface SalaryHistoryRepository extends JpaRepository<SalaryHistory, Long>, JpaSpecificationExecutor<SalaryHistory> {

}
