package com.project.infrastructure.repository;

import com.project.infrastructure.model.Employee;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.JpaSpecificationExecutor;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public interface EmployeeRepository extends JpaRepository<Employee, Long>, JpaSpecificationExecutor<Employee> {

    boolean existsByFirstName(String firstName);
    boolean existsByLastName(String lastName);
    boolean existsByEmail(String email);
    boolean existsByNationalId(String nationalId);
    boolean existsByPhone(String phone);

    Optional<Employee> findByFirstName(String firstName);
    Optional<Employee> findByLastName(String lastName);

    List<Employee> findAllByOrderBySalaryDesc(Pageable pageable);
    List<Employee> findAllByOrderBySalaryAsc(Pageable pageable);




    @Query(value = "SELECT e FROM Employee e WHERE e.phone = :phone OR e.email = :email OR e.nationalId = :nationalId OR e.bankAccountNumber = :bankAccountNumber OR e.taxIdNumber = :taxIdNumber OR e.profilePhotoUrl = :profilePhotoUrl")
    List<Employee> findConflicts(@Param("phone") String phone,
                                 @Param("email") String email,
                                 @Param("nationalId") String nationalId,
                                 @Param("bankAccountNumber") String bankAccountNumber,
                                 @Param("taxIdNumber") String taxIdNumber,
                                 @Param("profilePhotoUrl") String profilePhotoUrl);

}
