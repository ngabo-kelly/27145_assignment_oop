package id_27145.q3;

import java.time.LocalDate;
import java.util.Scanner;

public class Payment extends Taxassessment {
    private LocalDate paymentDate;
    private double paymentAmount;

    // ADD THIS FIELD (needed by getAssessedTax)
    protected double assessedTax;

    public Payment(int id, LocalDate c, LocalDate u, String authorityName, String region, String email,
                   String categoryName, double rate, String code,
                   String tin, String taxpayerName, String address,
                   String employerName, String employerTIN, String contact,
                   String employeeName, double salary, String employeeTIN,
                   String declarationMonth, double totalIncome,
                   LocalDate assessmentDate, LocalDate paymentDate, double paymentAmount)
            throws TaxDataException {

        super(id, c, u, authorityName, region, email, categoryName, rate, code, tin, taxpayerName, address,
                employerName, employerTIN, contact, employeeName, salary, employeeTIN,
                declarationMonth, totalIncome, assessmentDate);

        // compute the tax using values inherited from Taxassessment
        assessedTax = rate * totalIncome;  // YOU CAN MODIFY THIS FORMULA IF NEEDED

        setPaymentDate(paymentDate);
        setPaymentAmount(paymentAmount);
    }

    public void setPaymentDate(LocalDate paymentDate) throws TaxDataException {
        if (paymentDate == null) throw new TaxDataException("paymentDate required");
        this.paymentDate = paymentDate;
    }

    public void setPaymentAmount(double paymentAmount) throws TaxDataException {
        if (paymentAmount <= 0) throw new TaxDataException("paymentAmount must be > 0");
        this.paymentAmount = paymentAmount;
    }

    public LocalDate getPaymentDate() { return paymentDate; }
    public double getPaymentAmount() { return paymentAmount; }

    // ADD THIS METHOD — FIXES YOUR ERROR
    public double getAssessedTax() {
        return assessedTax;
    }
}
