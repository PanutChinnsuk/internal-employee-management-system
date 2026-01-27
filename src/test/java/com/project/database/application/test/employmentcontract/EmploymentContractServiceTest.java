package com.project.database.application.test.employmentcontract;

import com.project.api.dto.employmentcontract.EmploymentContractCreateDTO;
import com.project.api.dto.employmentcontract.EmploymentContractForcedUpdateDTO;
import com.project.api.request.employmentcontract.CreateEmploymentContractRequest;
import com.project.api.request.employmentcontract.EmploymentContractIdRequest;
import com.project.api.request.employmentcontract.ForcedUpdateEmploymentContractRequest;
import com.project.api.request.employmentcontract.ReactivateEmploymentContractRequest;
import com.project.application.employmentcontract.service.*;
import com.project.application.service.EmployeeService;
import com.project.application.service.EmploymentContractService;
import com.project.database.application.TestHelper;
import com.project.database.application.requesttemplate.employmentcontract.EmploymentContractObjectTemplate;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.ArgumentMatcher;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.time.LocalDate;
import java.time.temporal.ChronoUnit;
import java.util.List;

import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
public class EmploymentContractServiceTest {
    @Mock EmploymentContractCreateService employmentContractCreateService;
    @Mock EmploymentContractDeleteService employmentContractDeleteService;
    @Mock EmploymentContractStatusService employmentContractStatusService;
    @Mock EmploymentContractUpdateService employmentContractUpdateService;
    @Mock EmploymentContractViewerService employmentContractViewerService;


    @InjectMocks
    EmploymentContractService employmentContractService;

    @Test
    void create_employment_contract_test() {
        CreateEmploymentContractRequest r1 = new CreateEmploymentContractRequest();
        r1.setEmploymentContractCreateDTO(EmploymentContractObjectTemplate.getEmploymentContractCreateDTO());


        when(employmentContractCreateService.createEmploymentContract(
                any(EmploymentContractCreateDTO.class)
        )).thenReturn(EmploymentContractObjectTemplate.getEmploymentContractInternalDTO());


        TestHelper.assertNotNullList(employmentContractService.createEmploymentContract(
                List.of(r1)
        ));

        verify(employmentContractCreateService).createEmploymentContract(
                any(EmploymentContractCreateDTO.class)
        );
    }

    @Test
    void intentional_delete_employment_contract_test() {
        EmploymentContractIdRequest r1 = new EmploymentContractIdRequest();
        r1.setEmploymentContractId(6L);

        when(employmentContractDeleteService.intentionalDeleteEmploymentContract(
                anyLong()
        )).thenReturn(EmploymentContractObjectTemplate.getEmploymentContractInternalDTO());

        TestHelper.assertNotNullList(employmentContractService.intentionalDeleteEmploymentContract(
                List.of(r1)
        ));

        verify(employmentContractDeleteService).intentionalDeleteEmploymentContract(
                anyLong()
        );
    }

    @Test
    void terminate_employment_contract_test() {
        EmploymentContractIdRequest r1 = new EmploymentContractIdRequest();
        r1.setEmploymentContractId(6L);

        when(employmentContractStatusService.terminateEmploymentContract(
                anyLong()
        )).thenReturn(EmploymentContractObjectTemplate.getEmploymentContractInternalDTO());

        TestHelper.assertNotNullList(employmentContractService.terminateEmploymentContract(
                List.of(r1)
        ));

        verify(employmentContractStatusService).terminateEmploymentContract(
                anyLong()
        );
    }

    @Test
    void intentional_unterminate_employment_contract_test() {
        EmploymentContractIdRequest r1 = new EmploymentContractIdRequest();
        r1.setEmploymentContractId(6L);

        when(employmentContractStatusService.intentionalUnterminateEmploymentContract(
                anyLong()
        )).thenReturn(EmploymentContractObjectTemplate.getEmploymentContractInternalDTO());

        TestHelper.assertNotNullList(employmentContractService.intentionalUnterminateEmploymentContract(
                List.of(r1)
        ));

        verify(employmentContractStatusService).intentionalUnterminateEmploymentContract(
                anyLong()
        );
    }

    @Test
    void reactivate_employment_contract_test() {
        ReactivateEmploymentContractRequest r1 = new ReactivateEmploymentContractRequest();
        r1.setEmploymentContractId(6L);
        r1.setNewStartDate(LocalDate.now());
        r1.setNewEndDate(LocalDate.now().plus(1, ChronoUnit.YEARS));



        when(employmentContractStatusService.reactivateEmploymentContract(
                anyLong(), any(LocalDate.class), any(LocalDate.class)
        )).thenReturn(EmploymentContractObjectTemplate.getEmploymentContractInternalDTO());

        TestHelper.assertNotNullList(employmentContractService.reactivateEmploymentContract(
                List.of(r1)
        ));

        verify(employmentContractStatusService).reactivateEmploymentContract(
                anyLong(), any(LocalDate.class), any(LocalDate.class)
        );
    }


    @Test
    void intentional_suspend_employment_contract_test() {
        EmploymentContractIdRequest r1 = new EmploymentContractIdRequest();
        r1.setEmploymentContractId(6L);

        when(employmentContractStatusService.suspendEmploymentContract(
                anyLong()
        )).thenReturn(EmploymentContractObjectTemplate.getEmploymentContractInternalDTO());

        TestHelper.assertNotNullList(employmentContractService.suspendEmploymentContract(
                List.of(r1)
        ));

        verify(employmentContractStatusService).suspendEmploymentContract(
                anyLong()
        );
    }

    @Test
    void intentional_unsuspend_employment_contract_test() {
        EmploymentContractIdRequest r1 = new EmploymentContractIdRequest();
        r1.setEmploymentContractId(6L);

        when(employmentContractStatusService.unsuspendEmploymentContract(
                anyLong()
        )).thenReturn(EmploymentContractObjectTemplate.getEmploymentContractInternalDTO());

        TestHelper.assertNotNullList(employmentContractService.unsuspendEmploymentContract(
                List.of(r1)
        ));

        verify(employmentContractStatusService).unsuspendEmploymentContract(
                anyLong()
        );
    }

    @Test
    void forced_update_employment_contract_test() {
        ForcedUpdateEmploymentContractRequest r1 = new ForcedUpdateEmploymentContractRequest();
        r1.setEmploymentContractId(6L);
        r1.setEmploymentContractForcedUpdateDTO(EmploymentContractObjectTemplate.getEmploymentContractForcedUpdateDTO());

        when(employmentContractUpdateService.forcedUpdateEmploymentContract(anyLong(),
                any(EmploymentContractForcedUpdateDTO.class)))
                .thenReturn(EmploymentContractObjectTemplate.getEmploymentContractInternalDTO());

        TestHelper.assertNotNullList(employmentContractService.forcedUpdateEmploymentContract(
                List.of(r1)
        ));

        verify(employmentContractUpdateService).forcedUpdateEmploymentContract(
                anyLong(), any(EmploymentContractForcedUpdateDTO.class)
        );
    }
}
