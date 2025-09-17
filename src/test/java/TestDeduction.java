import com.example.payrollsystem.model.Deduction;

public class TestDeduction {
    public static void main(String[] args) {
        Deduction deduction = new Deduction(53500,26_750);
        System.out.println(deduction.getSss());
        System.out.println(deduction.getPagibig());
        System.out.println(deduction.getPhilhealth());
        System.out.println(deduction.getWithholdingTax());
        System.out.print(deduction.getWithholdingTax() + deduction.totalContribution());
    }
}
