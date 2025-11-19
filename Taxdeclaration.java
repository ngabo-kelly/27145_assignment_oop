package id_27145.q3;
import java.time.LocalDate;
import java.util.Scanner;
public class Taxdeclaration extends Employee {
    private String declarationMonth;
    private double totalIncome;

    public Taxdeclaration(int id, LocalDate c, LocalDate u, String authorityName, String region, String email,
                          String categoryName, double rate, String code,
                          String tin, String taxpayerName, String address,
                          String employerName, String employerTIN, String contact,
                          String employeeName, double salary, String employeeTIN,
                          String declarationMonth, double totalIncome) throws TaxDataException {
        super(id, c, u, authorityName, region, email, categoryName, rate, code, tin, taxpayerName, address,
                employerName, employerTIN, contact, employeeName, salary, employeeTIN);
        setDeclarationMonth(declarationMonth);
        setTotalIncome(totalIncome);
    }

    public void setDeclarationMonth(String declarationMonth) throws TaxDataException {
        if (declarationMonth == null || declarationMonth.isBlank())
            throw new TaxDataException("declarationMonth required");
        this.declarationMonth = declarationMonth;
    }

    public void setTotalIncome(double totalIncome) throws TaxDataException {
        if (totalIncome < 0) throw new TaxDataException("totalIncome cannot be negative");
        this.totalIncome = totalIncome;
    }

    public String getDeclarationMonth() { return declarationMonth; }
    public double getTotalIncome() { return totalIncome; }
}
