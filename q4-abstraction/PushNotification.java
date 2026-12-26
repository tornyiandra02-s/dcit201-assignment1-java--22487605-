//Sandra Tornyi    22487605    Question 4
public class PushNotification {
    private final String recipient;
    private final String message;

    public PushNotification(String recipient, String message) {
        this.recipient = recipient;
        this.message = message;
    }

    public String getRecipient() {
        return recipient;
    }

    public String getMessage() {
        return message;
    }

    public String getChannel() {
        return "PUSH";
    }

    public boolean isValidRecipient() {
        String r = recipient;
        return r != null && r.startsWith("tok_") && r.length() >= 12;
    }

    public double getCost() {
        return 0.0;
    }
}
