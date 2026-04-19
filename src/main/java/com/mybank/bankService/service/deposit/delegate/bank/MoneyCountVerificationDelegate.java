package com.mybank.bankService.service.deposit.delegate.bank;

import com.mybank.bankService.model.DepositContract;
import lombok.extern.slf4j.Slf4j;
import org.camunda.bpm.engine.delegate.BpmnError;
import org.camunda.bpm.engine.delegate.DelegateExecution;
import org.camunda.bpm.engine.delegate.JavaDelegate;
import org.springframework.stereotype.Component;

import java.math.BigDecimal;

import static com.mybank.bankService.util.Constants.NOT_ENOUGH_MONEY;

@Slf4j
@Component("moneyCountVerificationDelegate")
public class MoneyCountVerificationDelegate implements JavaDelegate {

    @Override
    public void execute(DelegateExecution delegateExecution) throws Exception {

        log.info("the MoneyCountVerificationDelegate has started...");

        var paidMoneyDouble = (Double) delegateExecution.getVariable("paidMoney");
        var paidMoney = BigDecimal.valueOf(paidMoneyDouble);

        var preparedDepositContract = (DepositContract) delegateExecution.getVariable("preparedDepositContract");
        var minimalSumToReplenish = preparedDepositContract.getMinimalSum();

        if (isClientPayedEnoughMoney(paidMoney, minimalSumToReplenish)) {
            putMoneyToSafe(paidMoney);
        } else {
            throw new BpmnError(NOT_ENOUGH_MONEY,
                    "Client does not have enough money to deposit replenish");
        }

    }

    private void putMoneyToSafe(BigDecimal paidMoney) {
        log.info(String.format("The bank worker put relayed by client money %s to the safe...", paidMoney));
    }
    private boolean isClientPayedEnoughMoney(BigDecimal transferredMoneySum, BigDecimal minimalSumToReplenish) {
        log.info("Count the relayed by client money is...");

        return transferredMoneySum.compareTo(minimalSumToReplenish) >= 0;
    }
}
