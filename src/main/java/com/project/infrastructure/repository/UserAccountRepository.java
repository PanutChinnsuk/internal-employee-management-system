package com.project.infrastructure.repository;

import com.project.infrastructure.model.Employee;
import com.project.infrastructure.model.UserAccount;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.JpaSpecificationExecutor;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public interface UserAccountRepository extends JpaRepository<UserAccount, Long>, JpaSpecificationExecutor<UserAccount> {
    boolean existsByUserName(String userName);

    Optional<UserAccount> findByUserName(String userName);

    @Query(value = "SELECT u FROM UserAccount u WHERE u.employee = :employee")
    Optional<UserAccount> findCreatedAccount(@Param("employee") Employee employee);



    @Query(value = "SELECT u FROM UserAccount u WHERE u.userName = :userName")
    List<UserAccount> findConflicts(@Param("userName") String userName);

}
