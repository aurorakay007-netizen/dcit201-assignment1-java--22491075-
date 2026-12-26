/* STUDENT NAME: AFFRAM KELVIN AUGUSTINE SELORM
   STUDENT ID: 22491075
   QUESTION: 4
 */

public class NotificationTest {
    public static void main(String[] args) {
        NotificationService service = new NotificationService();

        service.add(new SmsNotification("0241234567", "Lectures start at 8am."));
        service.add(new EmailNotification("ama@example.com", "Your semester results are now available on the portal."));
        service.add(new PushNotification("tok_abc12345", "Library closes at 10pm."));
        service.add(new SmsNotification("12345", "This one has a bad number."));
        service.add(new SmsNotification("0551234567", "A".repeat(200))); // 2 parts

        double total = service.sendAll();
        System.out.printf("Total cost: GHS %.2f%n", total);

        System.out.println();
        service.scheduleAll("2027-01-15 09:00");
    }
}
