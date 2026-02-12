package com.airtribe.meditrack.interfaces;
import com.airtribe.meditrack.interfaces.Payable;

public interface Payable {

    double calculateAmount();

    default void printPaymentMessage() {
        System.out.println("Processing payment...");
    }
}
