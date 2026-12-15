public class PushChannel implements NotificationChannel {
    public boolean supports(NotificationRequest request) { return request != null && request.recipient() != null && request.recipient().matches("[A-Za-z0-9_-]{1,25}"); }
    public NotificationResult send(NotificationRequest request) {
        return supports(request) ? new NotificationResult(true,"Simulated push delivery to " + request.recipient()) : new NotificationResult(false,"Invalid recipient");
    }
}
