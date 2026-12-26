/* STUDENT NAME: AFFRAM KELVIN AUGUSTINE SELORM
   STUDENT ID: 22491075
   QUESTION: 2
 */

public class Taxi extends Vehicle {
    private final boolean airConditioned;

    public Taxi(String registrationNumber, double baseFare, boolean isAirConditioned) {
        super(registrationNumber, 4, baseFare);
        this.airConditioned = isAirConditioned;
    }

    public boolean isAirConditioned() {
        return airConditioned;
    }

    @Override
    public double calculateFare(double km) {
        double fare = super.calculateFare(km);
        return airConditioned ? fare * 1.02 : fare;
    }

    @Override
    public String getDetails() {
        return super.getDetails() + " | A/C: " + (isAirConditioned() ? "Yes" : "No");
    }
}



