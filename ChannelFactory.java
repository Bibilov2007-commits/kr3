import java.util.*;
public class ChannelFactory {
    private final Map<String,NotificationChannel> channels;
    public ChannelFactory(Map<String,NotificationChannel> channels) { this.channels = Map.copyOf(channels); }
    public NotificationChannel get(String type) { return channels.get(type.toUpperCase(Locale.ROOT)); }
    public static ChannelFactory standard() { return new ChannelFactory(Map.of("EMAIL",new EmailChannel(),"SMS",new SmsChannel(),"INTERNAL",new InternalChannel(),"PUSH",new PushChannel())); }
}
