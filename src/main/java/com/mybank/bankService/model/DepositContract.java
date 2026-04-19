package com.mybank.bankService.model;

import lombok.*;
import lombok.experimental.Accessors;
import lombok.experimental.FieldDefaults;

import java.io.Serializable;
import java.math.BigDecimal;
import java.time.OffsetDateTime;
import java.util.UUID;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
@Accessors(chain = true)
@FieldDefaults(level = AccessLevel.PRIVATE)
public class DepositContract implements Serializable {

    UUID id;
    String name;
    BigDecimal minimalSum;
    OffsetDateTime openDate;
    OffsetDateTime closeDate;

    String clientName;
    String clientSurName;
    String clientPhoneNumber;



}
