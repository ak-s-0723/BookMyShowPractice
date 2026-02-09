package org.example.bookmyshow1.models;

import lombok.Getter;
import lombok.Setter;

@Setter
@Getter
public class Payment extends BaseModel {
    private String referenceNumber;
    private PaymentStatus paymentStatus;
    private Double amount;
    private PaymentMode paymentMode;
}
