package com.mybank.bankService.service.deposit.delegate.bank;

import lombok.extern.slf4j.Slf4j;
import org.camunda.bpm.engine.delegate.DelegateExecution;
import org.camunda.bpm.engine.delegate.JavaDelegate;
import org.springframework.stereotype.Component;

import static com.mybank.bankService.util.Constants.BANK_DEPOSITS;

@Slf4j
@Component("depositListProvidingDelegate")
public class DepositListProvidingDelegate implements JavaDelegate {


    @Override
    public void execute(DelegateExecution delegateExecution) throws Exception {

        log.info("The DepositListProvidingDelegate has started .. ");

        // todo obtain the list of deposit from DB

        log.info(String.format("The list of Deposits provided by Bank : %s ",BANK_DEPOSITS));
        delegateExecution.setVariable("bankDeposits",BANK_DEPOSITS);
    }
}
