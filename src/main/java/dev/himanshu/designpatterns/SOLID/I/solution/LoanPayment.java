package dev.himanshu.designpatterns.SOLID.I.solution;

import java.util.List;

public class LoanPayment implements Loan{
    @Override
    public void initiateLoanSettlement() {

    }

    @Override
    public void initiateRePayment() {

    }

    @Override
    public Object status() {
        return null;
    }

    @Override
    public List<Object> getPayments() {
        return List.of();
    }
}
