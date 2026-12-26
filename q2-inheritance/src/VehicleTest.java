/* STUDENT NAME: AFFRAM KELVIN AUGUSTINE SELORM
   STUDENT ID: 22491075
   QUESTION: 2
 */

public class VehicleTest {
    public static void main(String[] args) {
        Vehicle[] vehicles = {
                new Vehicle("GR-0001-24", 10, 5.00),
                new Trotro("GR-1234-24", 15, 2.00, "Circle - Madina"),
                new Taxi("GR-5678-24", 3.00, true),
                new IntercityBus("AS-4321-24", 50, 20.00, "OA Travel & Tours"),
                new VipBus("GW-9999-24", 40, 20.00, "VIP Jeoun", true)
        };

        double km = 20;
        for (Vehicle v : vehicles) {
            System.out.println(v.getClass().getSimpleName() + ": " + v.getDetails());
            System.out.printf("  Fare for %.0f km: GHS %.2f%n%n", km, v.calculateFare(km));
        }
    }
}
