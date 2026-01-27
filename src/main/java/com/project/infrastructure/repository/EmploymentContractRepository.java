package com.project.infrastructure.repository;

import com.project.core.enumlist.ContractStatus;
import com.project.infrastructure.model.EmploymentContract;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.JpaSpecificationExecutor;
import org.springframework.data.jpa.repository.Modifying;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.time.LocalDate;
import java.util.List;

@Repository
public interface EmploymentContractRepository extends JpaRepository<EmploymentContract, Long>, JpaSpecificationExecutor<EmploymentContract> {

    @Modifying(clearAutomatically = true, flushAutomatically = true)
    @Query(value = "UPDATE EmploymentContract ec SET ec.contractStatus = :newValue WHERE ec.startDate <= :dateTime AND ec.contractStatus = :pendingStatus")
    int activeReachedPendingContracts(@Param("newValue")ContractStatus newValue,
                               @Param("dateTime") LocalDate dateTime,
                               @Param("pendingStatus")ContractStatus pendingStatus);

    @Modifying(clearAutomatically = true, flushAutomatically = true)
    @Query(value = "UPDATE EmploymentContract ec SET ec.contractStatus = :newValue WHERE ec.endDate <= :dateTime AND ec.contractStatus = :activeStatus")
    int expireEndedContracts(@Param("newValue")ContractStatus newValue,
                               @Param("dateTime")LocalDate dateTime,
                               @Param("activeStatus")ContractStatus activeStatus);

    @Query(value = "SELECT ec FROM EmploymentContract ec WHERE ec.fileUrl = :fileUrl")
    List<EmploymentContract> findConflicts(@Param("fileUrl") String fileUrl);


}
