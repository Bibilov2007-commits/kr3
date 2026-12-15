public class SmsChannel implements NotificationChannel {
    public boolean supports(NotificationRequest request) { return request != null && request.recipient() != null && request.recipient().matches("\\+[1-9][0-9]{7,14}"); }
    public NotificationResult send(NotificationRequest request) {
        return supports(request) ? new NotificationResult(true,"Simulated sms delivery to " + request.recipient()) : new NotificationResult(false,"Invalid recipient");
    }
}
