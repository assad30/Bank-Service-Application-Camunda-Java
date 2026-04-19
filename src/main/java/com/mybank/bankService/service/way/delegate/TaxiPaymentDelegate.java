package com.mybank.bankService.service.way.delegate;

import com.mybank.bankService.model.Client;
import lombok.extern.slf4j.Slf4j;
import org.camunda.bpm.engine.delegate.DelegateExecution;
import org.camunda.bpm.engine.delegate.JavaDelegate;
import org.springframework.stereotype.Component;

import java.math.BigDecimal;

@Slf4j
@Component("taxiPaymentDelegate")
public class TaxiPaymentDelegate implements JavaDelegate {

    @Override
    public void execute(DelegateExecution execution) throws Exception {
        log.info("the TaxiPaymentDelegate has started");

        var client = (Client) execution.getVariable("client");
        var taxiCost = (String) execution.getVariable("taxiCost");

        var moneyOnWallet = client.getWallet().getMoneyCount().subtract(new BigDecimal(taxiCost));
        log.info(String.format("Client just has paid for the taxi about %s ",taxiCost));

        client.getWallet().setMoneyCount(moneyOnWallet);
    }
}
