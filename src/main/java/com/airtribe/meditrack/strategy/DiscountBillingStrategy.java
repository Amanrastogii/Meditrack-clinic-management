package com.airtribe.meditrack.strategy;

import com.airtribe.meditrack.interfaces.BillingStrategy;

public class DiscountBillingStrategy implements BillingStrategy {

    @Override
    public double calculate(double baseAmount) {
        double discount = baseAmount * 0.10; // 10% discount
        return baseAmount - discount;
    }
}
