package com.project.infrastructure.repository;

import com.project.infrastructure.model.Attendance;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.JpaSpecificationExecutor;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface AttendanceRepository extends JpaRepository<Attendance, Long>, JpaSpecificationExecutor<Attendance> {
    List<Attendance> findAllByOrderByWorkHoursDesc(Pageable pageable);
    List<Attendance> findAllByOrderByWorkHoursAsc(Pageable pageable);






}
