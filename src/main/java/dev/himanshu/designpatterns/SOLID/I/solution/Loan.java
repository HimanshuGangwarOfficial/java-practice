package dev.himanshu.designpatterns.SOLID.I.solution;


public interface Loan extends Payment {
    void initiateLoanSettlement();
    void initiateRePayment();
}
