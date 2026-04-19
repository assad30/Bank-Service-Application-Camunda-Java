package com.mybank.bankService.service.deposit.delegate.client;

import com.mybank.bankService.model.Client;
import com.mybank.bankService.model.DepositContract;
import lombok.extern.slf4j.Slf4j;
import org.camunda.bpm.engine.delegate.BpmnError;
import org.camunda.bpm.engine.delegate.DelegateExecution;
import org.camunda.bpm.engine.delegate.JavaDelegate;
import org.springframework.stereotype.Component;

import static com.mybank.bankService.util.Constants.NOT_ENOUGH_MONEY;

@Slf4j
@Component("depositReplenishmentDelegate")
public class DepositReplenishmentDelegate implements JavaDelegate {

    @Override
    public void execute(DelegateExecution delegateExecution) throws Exception {

        log.info("the DepositReplenishmentDelegate has started...");

        var client = (Client) delegateExecution.getVariable("client");
        System.out.println("client   Name  : "+client.getName());
        var preparedDepositContract = (DepositContract) delegateExecution.getVariable("preparedDepositContract");

        if (!isClientHasEnoughMoney(client, preparedDepositContract)) {
            throw new BpmnError(NOT_ENOUGH_MONEY,
                    "Client does not have enough money to deposit opening");
        }

    }
    private boolean isClientHasEnoughMoney(Client client, DepositContract preparedContract) {
        var moneyOnWallet = client.getWallet().getMoneyCount();
        System.out.println("moneyOnWallet    : "+moneyOnWallet);
        var depositMinimalSum = preparedContract.getMinimalSum();
        System.out.println("depositMinimalSum    : "+depositMinimalSum);

        return moneyOnWallet.compareTo(depositMinimalSum) >= 0;
    }
}
