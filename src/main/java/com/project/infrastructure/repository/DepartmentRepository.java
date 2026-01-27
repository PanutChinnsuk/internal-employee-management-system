package com.project.infrastructure.repository;

import com.project.infrastructure.model.Department;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.JpaSpecificationExecutor;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface DepartmentRepository extends JpaRepository<Department, Long>, JpaSpecificationExecutor<Department> {
    boolean existsByDepartmentName(String departmentName);


    @Query(value = "SELECT dep FROM Department dep WHERE dep.departmentName = :departmentName OR dep.description = :description")
    List<Department> findConflicts(@Param("departmentName") String departmentName, @Param("description") String description);


}
