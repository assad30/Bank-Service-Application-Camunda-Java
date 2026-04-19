package com.mybank.bankService.service.deposit.delegate.bank;

import com.mybank.bankService.model.Client;
import com.mybank.bankService.model.Deposit;
import com.mybank.bankService.model.DepositContract;
import lombok.extern.slf4j.Slf4j;
import org.camunda.bpm.engine.delegate.DelegateExecution;
import org.camunda.bpm.engine.delegate.JavaDelegate;
import org.springframework.stereotype.Component;

import java.time.OffsetDateTime;
import java.util.List;
import java.util.UUID;

import static com.mybank.bankService.util.Constants.BLANK_DEPOSIT_CONTRACT;

@Slf4j
@Component("documentPrepareDelegate")
public class DocumentPrepareDelegate implements JavaDelegate {

    @Override
    public void execute(DelegateExecution delegateExecution) throws Exception {

        log.info("the DocumentPrepareDelegate has started");

        var client = (Client) delegateExecution.getVariable("client");
        var depositName = (String) delegateExecution.getVariable("depositName");
        var deposits = (List<Deposit>) delegateExecution.getVariable("bankDeposits");

        var choosenDeposit = deposits.stream()
                .filter(deposit -> deposit.getName().equals(depositName))
                .findAny()
                .orElseThrow(() -> new IllegalArgumentException("Deposit with name "+depositName+" does not present"));

        // toto goto database for deposit contract obtaining
        var blankDepositContract = BLANK_DEPOSIT_CONTRACT;

        var depositContract = fillDeposit(blankDepositContract, choosenDeposit, client);
        delegateExecution.setVariable("preparedDepositContract",depositContract);
    }

    private DepositContract fillDeposit(DepositContract blankDepositContract, Deposit choosenDepost, Client client) {

        var passport = client.getPassport();

       return blankDepositContract.setId(UUID.randomUUID())
                                        .setName(choosenDepost.getName())
                                        .setMinimalSum(choosenDepost.getMinimalSum())
                                        .setOpenDate(OffsetDateTime.now())
                                        .setCloseDate(OffsetDateTime.now().plusMonths(choosenDepost.getTermInMonth().longValue()))

                                        .setClientName(client.getName())
                                        .setClientSurName(client.getSurname())
                                        .setClientPhoneNumber(client.getPhoneNumber());
    }
}
