package com.mybank.bankService.service;

import com.mybank.bankService.model.Client;
import org.springframework.stereotype.Component;


public interface ValidationService {

    boolean isClientWantedByPolice(Client client);

    boolean isClientInBlackList(Client client);

    boolean isValidPassport(Client client);

}
