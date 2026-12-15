import java.time.*;
public class Main {
    public static void main(String[] args) {
        try {
            if (args.length != 0 && args.length != 3) throw new IllegalArgumentException("Usage: Main room start end");
            LocalDateTime now = LocalDateTime.now();
            LocalDateTime start = args.length == 0 ? now.plusHours(1) : LocalDateTime.parse(args[1]);
            LocalDateTime end = args.length == 0 ? start.plusHours(1) : LocalDateTime.parse(args[2]);
            System.out.println(new BookingService(new BookingRepository()).book(args.length==0?"A":args[0],start,end,now));
        } catch (DateTimeException | IllegalArgumentException e) { System.out.println("Error: "+e.getMessage()); }
    }
}
