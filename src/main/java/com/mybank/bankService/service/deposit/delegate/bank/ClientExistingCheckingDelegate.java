package com.mybank.bankService.service.deposit.delegate.bank;

import com.mybank.bankService.model.Client;
import com.mybank.bankService.model.Passport;
import lombok.extern.slf4j.Slf4j;
import org.camunda.bpm.engine.delegate.DelegateExecution;
import org.camunda.bpm.engine.delegate.JavaDelegate;
import org.springframework.stereotype.Component;

import static com.mybank.bankService.util.Constants.BANK_ALREADY_CLIENT_INFO;

@Slf4j
@Component("clientExistingCheckingDelegate")
public class ClientExistingCheckingDelegate implements JavaDelegate {


    @Override
    public void execute(DelegateExecution delegateExecution) throws Exception {

        log.info("the clientExistingCheckingDelegate has started...");
        boolean isExistingUser = false;

        var client  = (Client) delegateExecution.getVariable("client");
        var passport = client.getPassport();

        var bankClientInfo = BANK_ALREADY_CLIENT_INFO;
        // todo call to DB for checking client existing
        isExistingUser = bankClientInfo.stream()
                .anyMatch(info -> matchesClientInfo(info,passport));

        if(isExistingUser){
            log.info(String.format("User with name :  %s is already client of our bank ",client.getName()));
        }else {
            log.info(String.format("User with name :  %s is not yet client of our bank ",client.getName()));
        }
        delegateExecution.setVariable("isExistingUser",isExistingUser);
    }

    private boolean matchesClientInfo(Passport info, Passport passport) {

        return info.getIdenticalNumber().equals(passport.getIdenticalNumber())
                && info.getName().equals(passport.getName())
                && info.getSurname().equals(passport.getSurname())
                && info.getBirthDate().equals(passport.getBirthDate());
    }
}
