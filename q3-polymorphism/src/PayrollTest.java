/* STUDENT NAME: AFFRAM KELVIN AUGUSTINE SELORM
   STUDENT ID: 22491075
   QUESTION: 3
 */

public class PayrollTest {
    public static void main(String[] args) {
        Employee[] staff = {
                new Employee("Kwame Mensah", "S001", 4500.00),
                new HourlyEmployee("Ama Serwaa", "H002", 15.00, 180),
                new CommissionEmployee("Kofi Boateng", "C003", 1500.00, 40000.00, 0.05),
                new Intern("Efua Owusu", "I004")
        };

        System.out.println("=== Staff ===");
        for (Employee e : staff) {
            System.out.println(e);
        }

        System.out.printf("%nTotal payroll: GHS %,.2f%n", Payroll.totalPayroll(staff));

        Employee chosen = staff[1];
        System.out.printf("%nBonus for %s%n", chosen.getName());
        System.out.printf("  Default (10%%): GHS %,.2f%n", Payroll.calculateBonus(chosen));
        System.out.printf("  At 15%%:        GHS %,.2f%n", Payroll.calculateBonus(chosen, 15));

        System.out.println("\n=== Descriptions ===");
        for (Employee e : staff) {
            System.out.println(Payroll.describe(e));
        }
    }
}