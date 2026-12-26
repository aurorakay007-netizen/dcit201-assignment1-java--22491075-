/* STUDENT NAME: AFFRAM KELVIN AUGUSTINE SELORM
   STUDENT ID: 22491075
   QUESTION: 3
 */

public class Intern extends Employee{
    public static final double STIPEND = 1200;

    public Intern(String name, String staffID) {
        super(name, staffID, STIPEND);
    }

    @Override
    public String getRole() {
        return "Intern";
    }
}
