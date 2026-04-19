package com.mybank.bankService.service.deposit.delegate.client;

import lombok.extern.slf4j.Slf4j;
import org.camunda.bpm.engine.delegate.BpmnError;
import org.camunda.bpm.engine.delegate.DelegateExecution;
import org.camunda.bpm.engine.delegate.JavaDelegate;
import org.springframework.stereotype.Component;

import java.util.Optional;

import static com.mybank.bankService.util.Constants.*;

@Slf4j
@Component("depositChoosingCountDelegate")
public class DepositChoosingCountDelegate implements JavaDelegate {

    @Override
    public void execute(DelegateExecution delegateExecution) throws Exception {
        log.info("the DepositChoosingCountDelegate has started...");

        var depositChoosingCount = Optional.ofNullable((Long) delegateExecution.getVariable("depositChoosingCount"))
                                            .orElse(1L);

        if(depositChoosingCount == BANK_DEPOSITS.size()){
            throw new BpmnError(NO_MORE_DEPOSITS_TO_OPEN,
                    "The count of chances to deposit choosing is greater then number of bank deposit ");
        }
        depositChoosingCount++;
        delegateExecution.setVariable("depositChoosingCount",depositChoosingCount);



    }
}
