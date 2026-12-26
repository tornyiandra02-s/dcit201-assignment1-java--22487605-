
//Sandra Tornyi    22487605    Question 4
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public class NotificationTest {
    public static void main(String[] args) {
        NotificationService service = new NotificationService();

        String longSms = "A".repeat(200);
        service.add(new SmsNotification("0241234567", "Mid-sem timetable released."));
        service.add(new SmsNotification("0551234567", longSms));
        service.add(new EmailNotification("student@ug.edu.gh", "Lab registration closes Friday."));
        service.add(new PushNotification("tok_device_998877", "New grade posted."));
        service.add(new EmailNotification("invalid-email", "Should fail validation."));
        service.add(new PushNotification("bad_token", "Should fail validation."));

        double totalCost = service.sendAll();
        System.out.printf(Locale.US, "Total Cost (valid notifications): GHS %.2f%n", totalCost);

        System.out.println("--- Scheduling ---");
        service.scheduleAll("2026-12-28 08:00");
    }

    abstract static class Notification {
        final String recipient;
        final String message;

        Notification(String recipient, String message) {
            this.recipient = recipient;
            this.message = message;
        }

        abstract boolean isValid();
        abstract double getCost();
        abstract String getType();
    }

    static class SmsNotification extends Notification {
        SmsNotification(String recipient, String message) { super(recipient, message); }

        boolean isValid() {
            return recipient != null && (recipient.matches("0[235][0-9]{8}")
                    || recipient.matches("\\+233[235][0-9]{8}"));
        }

        double getCost() { return ((message.length() + 159) / 160) * 0.05; }
        String getType() { return "SMS"; }
    }

    static class EmailNotification extends Notification {
        EmailNotification(String recipient, String message) { super(recipient, message); }

        boolean isValid() {
            return recipient != null && recipient.matches("^[A-Za-z0-9+_.-]+@[A-Za-z0-9.-]+\\.[A-Za-z]{2,}$");
        }

        double getCost() { return 0.02; }
        String getType() { return "EMAIL"; }
    }

    static class PushNotification extends Notification {
        PushNotification(String recipient, String message) { super(recipient, message); }

        boolean isValid() { return recipient != null && recipient.startsWith("tok_") && recipient.length() > 4; }
        double getCost() { return 0.01; }
        String getType() { return "PUSH"; }
    }

    static class NotificationService {
        private final List<Notification> notifications = new ArrayList<>();

        void add(Notification notification) { notifications.add(notification); }

        double sendAll() {
            double total = 0.0;
            for (Notification notification : notifications) {
                if (notification.isValid()) {
                    double cost = notification.getCost();
                    total += cost;
                    System.out.printf(Locale.US, "Sending %s to %s - GHS %.2f%n",
                            notification.getType(), notification.recipient, cost);
                } else {
                    System.out.printf("Invalid %s notification: %s%n",
                            notification.getType(), notification.recipient);
                }
            }
            return total;
        }

        void scheduleAll(String dateTime) {
            for (Notification notification : notifications) {
                if (notification.isValid()) {
                    System.out.printf("Scheduled %s notification for %s at %s%n",
                            notification.getType(), notification.recipient, dateTime);
                }
            }
        }
    }
}

