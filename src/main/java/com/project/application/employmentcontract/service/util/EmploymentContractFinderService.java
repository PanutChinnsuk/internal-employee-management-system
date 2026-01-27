package com.project.application.employmentcontract.service.util;


import com.project.core.exception.NotFound;
import com.project.infrastructure.model.EmploymentContract;
import com.project.infrastructure.repository.EmploymentContractRepository;
import org.springframework.stereotype.Service;

@Service
public class EmploymentContractFinderService {

    private final EmploymentContractRepository employmentContractRepository;



    public EmploymentContractFinderService(EmploymentContractRepository employmentContractRepository) {


        this.employmentContractRepository = employmentContractRepository;




    }

    public EmploymentContract quickGetEmploymentContract(final Long employmentContractId) {
        return employmentContractRepository.findById(employmentContractId).orElseThrow(() ->
                new NotFound("Failed to get employment contract" +
                        " : Employment contract not found by id of " + employmentContractId + "."));
    }

}
