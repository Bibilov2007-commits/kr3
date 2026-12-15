public class EmailChannel implements NotificationChannel {
    public boolean supports(NotificationRequest request) { return request != null && request.recipient() != null && request.recipient().matches("[^\\s@]+@[^\\s@]+\\.[^\\s@]+"); }
    public NotificationResult send(NotificationRequest request) {
        return supports(request) ? new NotificationResult(true,"Simulated email delivery to " + request.recipient()) : new NotificationResult(false,"Invalid recipient");
    }
}
