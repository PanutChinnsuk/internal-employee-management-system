package com.project.infrastructure.specification;

import com.project.infrastructure.model.Attendance;
import com.project.infrastructure.specification.specificationhelper.SpecificationHelper;
import org.springframework.data.jpa.domain.Specification;
import org.springframework.stereotype.Component;

import java.math.BigDecimal;
import java.time.LocalDateTime;

@Component
public class AttendanceSpecification {
    public Specification<Attendance> findByEmployeeId(final Long employeeId) {
        return SpecificationHelper.equal(employeeId, "employee", "employeeId");
    }

    public Specification<Attendance> findByWorkHoursRange(final BigDecimal min,
                                                          final BigDecimal max) {
        return SpecificationHelper.range(min, max, "workHours");
    }

    public Specification<Attendance> findWithinClockIn(final LocalDateTime minClockIn) {

        return SpecificationHelper.greaterThanEqual(minClockIn, "clockIn");
    }
    public Specification<Attendance> findWithinClockOut(final LocalDateTime maxClockOut) {

        return SpecificationHelper.greaterThanEqual(maxClockOut, "clockOut");
    }




    public Specification<Attendance> findByClockInRange(final LocalDateTime min,
                                                        final LocalDateTime max) {

        return SpecificationHelper.range(min, max, "clockIn");
    }

    public Specification<Attendance> findByClockOutRange(final LocalDateTime min,
                                                         final LocalDateTime max) {

        return SpecificationHelper.range(min, max, "clockOut");
    }






}
