//Sandra Tornyi    22487605    Question 4
public class EmailNotification implements Notification, Schedulable {
    private final String recipient;
    private final String message;

    public EmailNotification(String recipient, String message) {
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
        return "EMAIL";
    }

    @Override
    public boolean isValidRecipient() {
        String r = getRecipient();
        if (r == null) {
            return false;
        }
        int atIndex = r.indexOf('@');
        if (atIndex <= 0) {
            return false;
        }
        return r.indexOf('.', atIndex + 1) > atIndex + 1;
    }

    @Override
    public double getCost() {
        return 0.0;
    }

    public String send() {
        return "Email sent to " + getRecipient() + ": " + getMessage();
    }

    @Override
    public String schedule(String dateTime) {
        return "Email scheduled for " + dateTime + " to " + getRecipient();
    }
}

interface Schedulable {
    String schedule(String dateTime);
}

interface Notification {
    String getChannel();

    boolean isValidRecipient();

    double getCost();

    String send();
}

