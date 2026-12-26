//Sandra Tornyi    22487605    Question 4
public class SmsNotification {
    private final String recipient;
    private final String message;

    public SmsNotification(String recipient, String message) {
        this.recipient = recipient;
        this.message = message;
    }

    public String getRecipient() {
        return recipient;
    }

    public String getChannel() {
        return "SMS";
    }

    public boolean isValidRecipient() {
        return getRecipient() != null && getRecipient().matches("0\\d{9}");
    }

    public double getCost() {
        String msg = message == null ? "" : message;
        int blocks = Math.max(1, (int) Math.ceil(msg.length() / 160.0));
        return blocks * 0.05;
    }

    public String schedule(String dateTime) {
        return "SMS scheduled for " + dateTime + " to " + getRecipient();
    }
}
