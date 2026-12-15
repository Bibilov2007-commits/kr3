import java.util.Objects;
public class NotificationService {
    private final ChannelFactory factory;
    public NotificationService(ChannelFactory factory) { this.factory = Objects.requireNonNull(factory); }
    public NotificationResult notify(NotificationRequest r) {
        if (r==null || r.type()==null || r.type().isBlank() || r.recipient()==null || r.recipient().isBlank() || r.message()==null || r.message().isBlank()) return new NotificationResult(false,"Missing input");
        NotificationChannel c = factory.get(r.type());
        if (c==null) return new NotificationResult(false,"Unknown channel");
        if (!c.supports(r)) return new NotificationResult(false,"Invalid recipient");
        return c.send(r);
    }
}
