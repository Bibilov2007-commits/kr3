public class InternalChannel implements NotificationChannel {
    public boolean supports(NotificationRequest request) { return request != null && request.recipient() != null && request.recipient().matches("[A-Za-z0-9_]{3,30}"); }
    public NotificationResult send(NotificationRequest request) {
        return supports(request) ? new NotificationResult(true,"Simulated internal delivery to " + request.recipient()) : new NotificationResult(false,"Invalid recipient");
    }
}
