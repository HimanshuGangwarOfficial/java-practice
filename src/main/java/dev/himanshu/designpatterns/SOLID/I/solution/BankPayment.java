package dev.himanshu.designpatterns.SOLID.I.solution;

import java.util.List;

public class BankPayment implements Bank{

    @Override
    public void initiatePayments() {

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
