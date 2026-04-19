package com.mybank.bankService.service.deposit.delegate.client;

import com.mybank.bankService.model.Client;
import com.mybank.bankService.util.Constants;
import lombok.extern.slf4j.Slf4j;
import org.camunda.bpm.engine.delegate.BpmnError;
import org.camunda.bpm.engine.delegate.DelegateExecution;
import org.camunda.bpm.engine.delegate.JavaDelegate;
import org.springframework.stereotype.Component;

import java.util.Objects;

@Slf4j
@Component("passportProvidingDelegate")
public class PassportProvidingDelegate implements JavaDelegate {


    @Override
    public void execute(DelegateExecution delegateExecution) throws Exception {

        log.info("The passport PassportProvidingDelegate has started");

        var client = (Client) delegateExecution.getVariable("client");
        if(Objects.isNull(client.getPassport())){
            throw new BpmnError(Constants.SUDDEN_OPERATION_INTERRUPTION_ERROR,"The passport should be present");
        }

        log.info(String.format("Client %s has provided passport ",client.getPassport()));
    }
}
