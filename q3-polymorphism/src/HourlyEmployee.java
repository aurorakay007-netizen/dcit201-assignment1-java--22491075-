/* STUDENT NAME: AFFRAM KELVIN AUGUSTINE SELORM
   STUDENT ID: 22491075
   QUESTION: 3
 */

public class HourlyEmployee extends Employee {
    private static final double NORMAL_HOURS = 160;
    private static final double OVERTIME_MULTIPLIER = 1.5;

    private  double hourlyRate;
    private  double hoursWorked;

    public HourlyEmployee(String name, String staffID, double hourlyRate, double hoursWorked) {
        super(name, staffID, hourlyRate);
        this.hourlyRate = hourlyRate;
        this.hoursWorked = hoursWorked;
    }

    public double getHourlyRate() {
        return hourlyRate;
    }

    public double getHoursWorked() {
        return hoursWorked;
    }

    @Override
    public double calculatePay() {
        if (hoursWorked <= 160) {
            return hoursWorked * hourlyRate;
        }
        else {
            double overtime = hoursWorked - NORMAL_HOURS;
            return (hoursWorked * hourlyRate) + (overtime * hourlyRate * OVERTIME_MULTIPLIER);
        }
    }

    @Override
    public String getRole() {
        return "Hourly";
    }
}
