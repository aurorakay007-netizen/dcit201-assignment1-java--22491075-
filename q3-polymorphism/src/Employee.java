/* STUDENT NAME: AFFRAM KELVIN AUGUSTINE SELORM
   STUDENT ID: 22491075
   QUESTION: 3
 */

public class Employee {
    private String name;
    private String staffID;
    private double monthlySalary;

    public Employee(String name, String staffID, double monthlySalary) {
        this.name = name;
        this.staffID = staffID;
        this.monthlySalary = monthlySalary;
    }

    public String getName() {
        return name;
    }

    public String getStaffID() {
        return staffID;
    }

    public double calculatePay() {
        return monthlySalary;
    }

    public String getRole() {
        return "Salaried";
    }


    @Override
    public String toString() {
        return String.format("ID: %s | Name: %s | Role: %s | Pay: GHS %,.2f", getStaffID(), getName(), getRole(), calculatePay());
    }
}


