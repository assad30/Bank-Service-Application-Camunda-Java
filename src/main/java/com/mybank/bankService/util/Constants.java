package com.mybank.bankService.util;

import com.mybank.bankService.model.*;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.List;

public class Constants {

    public static final String MAIN_DEPOSIT_CREDIT_PROCESS = "MainDepositCreditProcess";

    public static final String SUDDEN_OPERATION_INTERRUPTION_ERROR = "SUDDEN_OPERATION_INTERRUPTION_ERROR";

    public static final String NO_MORE_DEPOSITS_TO_OPEN = "NO_MORE_DEPOSITS_TO_OPEN";


    public static final String VERIFICATION_SMS_NOT_OBTAINED = "VERIFICATION_SMS_NOT_OBTAINED";
    public static final String LIMIT_OF_VERIFICATION_SMS_ATTEMPTS_EXCEEDED = "LIMIT_OF_VERIFICATION_SMS_ATTEMPTS_EXCEEDED";

    public static final String NOT_ENOUGH_MONEY ="NOT_ENOUGH_MONEY";
    private static final Wallet ASSAD_WALLET = Wallet.builder()
            .moneyCount(BigDecimal.valueOf(100.30))
            .build();

    private static final Wallet SAMUAL_WALLET = Wallet.builder()
            .moneyCount(BigDecimal.valueOf(20.20))
            .build();

    private static final Wallet KHAN_WALLET = Wallet.builder()
            .moneyCount(BigDecimal.valueOf(230.52))
            .build();
    public static final Passport ASSAD_PASSPORT = Passport.builder()

            .identicalNumber("KHI123456")
            .name("Assadullah")
            .surname("Buriro")
            .address("Karachi")
            .birthDate(LocalDate.parse("1991-12-06"))
            .validFrom(LocalDate.parse("2021-12-06"))
            .validTo(LocalDate.parse("2027-12-06"))
            .build();

    public static final Passport SAMUAL_PASSPORT = Passport.builder()

            .identicalNumber("USA85464")
            .name("SAMUAL")
            .surname("Hjelmet")
            .address("USA")
            .birthDate(LocalDate.parse("1993-12-06"))
            .validFrom(LocalDate.parse("2025-12-06"))
            .validTo(LocalDate.parse("2028-12-06"))
            .build();

    public static final Passport MIKE_PASSPORT = Passport.builder()

            .identicalNumber("MC685464")
            .name("Mike")
            .surname("Klinton")
            .address("White house")
            .birthDate(LocalDate.parse("1965-11-02"))
            .validFrom(LocalDate.parse("2020-12-06"))
            .validTo(LocalDate.parse("2023-12-06"))
            .build();

    public static final Client ASSAD = Client.builder()

            .id("30")
            .name("Assadullah")
            .surname("Buriro")
            .address("Karachi")
            .phoneNumber("+92301548452")
            .birthDate(LocalDate.parse("1991-12-06"))
            .wallet(ASSAD_WALLET)
            .passport(ASSAD_PASSPORT)
            .build();

    public static final Client MIKE = Client.builder()
            .id("4")
            .name("Mike")
            .surname("Klinton")
            .address("White House")
            .phoneNumber("+375222333")
            .birthDate(LocalDate.parse("1965-01-04"))
            .wallet(null)
            .passport(MIKE_PASSPORT)
            .build();

    public static final Client SAMUAL = Client.builder()

            .id("35")
            .name("SAMUAL")
            .surname("Hjelmet")
            .address("USA DS")
            .phoneNumber("+9362698452")
            .birthDate(LocalDate.parse("1980-12-06"))
            .wallet(SAMUAL_WALLET)
            .passport(SAMUAL_PASSPORT)
            .build();

    public static final Client KHAN = Client.builder()

                                            .id("33")
                                            .name("Khan")
                                            .surname("Sindhi")
                                            .address("Larkana")
                                            .phoneNumber("+9230154574")
                                            .birthDate(LocalDate.parse("1997-11-02"))
                                            .wallet(KHAN_WALLET)
                                            .passport(null)
                                            .build();

    public static final Deposit EARLY_SPRING = Deposit.builder()

                                                    .name("Early-Spring")
                                                    .currency("USD")
                                                    .isCapitalized(true)
                                                    .minimalSum(new BigDecimal("10.00"))
                                                    .percentage(10.00)
                                                    .currentSum(BigDecimal.ZERO)
                                                    .termInMonth(3)
                                                    .build();

    public static final Deposit HOT_SUMMER = Deposit.builder()

                                                    .name("Hot-Summer")
                                                    .currency("USD")
                                                    .isCapitalized(true)
                                                    .minimalSum(new BigDecimal("100.00"))
                                                    .percentage(15.00)
                                                    .currentSum(BigDecimal.ZERO)
                                                    .termInMonth(6)
                                                    .build();

    public static final Deposit COLORFUL_AUTUMN = Deposit.builder()

                                                    .name("Colorful-Autumn")
                                                    .currency("USD")
                                                    .isCapitalized(false)
                                                    .minimalSum(new BigDecimal("50.00"))
                                                    .percentage(12.00)
                                                    .currentSum(BigDecimal.ZERO)
                                                    .termInMonth(9)
                                                    .build();
    public static final List<Deposit> BANK_DEPOSITS = List.of(EARLY_SPRING,HOT_SUMMER,COLORFUL_AUTUMN);
    public static final List<Passport> BANK_ALREADY_CLIENT_INFO = List.of(ASSAD_PASSPORT,SAMUAL_PASSPORT);

    public static final List<Client> POLICE_WANTED_LIST = List.of(MIKE);
    public static final List<Client> BANK_BLACK_LIST = List.of(MIKE);

    public static final DepositContract BLANK_DEPOSIT_CONTRACT = new DepositContract();
}
