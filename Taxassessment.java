package id_27145.q3;
import java.time.LocalDate;
import java.util.Scanner;
public class Taxassessment extends Taxdeclaration {
    private LocalDate assessmentDate;
    private double assessedTax;

    public Taxassessment(int id, LocalDate c, LocalDate u, String authorityName, String region, String email,
                         String categoryName, double rate, String code,
                         String tin, String taxpayerName, String address,
                         String employerName, String employerTIN, String contact,
                         String employeeName, double salary, String employeeTIN,
                         String declarationMonth, double totalIncome,
                         LocalDate assessmentDate) throws TaxDataException {
        super(id, c, u, authorityName, region, email, categoryName, rate, code, tin, taxpayerName, address,
                employerName, employerTIN, contact, employeeName, salary, employeeTIN, declarationMonth, totalIncome);
        setAssessmentDate(assessmentDate);
        this.assessedTax = computeTax();
    }

    public void setAssessmentDate(LocalDate assessmentDate) throws TaxDataException {
        if (assessmentDate == null) throw new TaxDataException("assessmentDate required");
        this.assessmentDate = assessmentDate;
    }



    public double computeTax() {
        return getSalary() * getSalary(); // simple tax = salary * rate
    }

    public LocalDate getAssessmentDate() { return assessmentDate; }
    public double getAssessedTax() { return assessedTax; }
}
