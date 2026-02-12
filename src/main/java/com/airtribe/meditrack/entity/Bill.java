package com.airtribe.meditrack.entity;

import com.airtribe.meditrack.constants.Constants;
import com.airtribe.meditrack.interfaces.Payable;
import com.airtribe.meditrack.interfaces.BillingStrategy;

public class Bill implements Payable {

    private String billId;
    private Patient patient;
    private Doctor doctor;
    private double baseAmount;
    private BillingStrategy billingStrategy;

    public Bill(String billId,
                Patient patient,
                Doctor doctor,
                double baseAmount,
                BillingStrategy billingStrategy) {

        this.billId = billId;
        this.patient = patient;
        this.doctor = doctor;
        this.baseAmount = baseAmount;
        this.billingStrategy = billingStrategy;
    }


    @Override
    public double calculateAmount() {
        return billingStrategy.calculate(baseAmount);


    }

    public BillSummary generateSummary() {
        return new BillSummary(
                billId,
                patient.getName(),
                calculateAmount()
        );
    }

    @Override
    public String toString() {
        return "Bill{" +
                "billId='" + billId + '\'' +
                ", patient=" + patient.getName() +
                ", doctor=" + doctor.getName() +
                ", totalAmount=" + calculateAmount() +
                '}';
    }
}
