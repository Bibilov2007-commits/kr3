import java.time.*;
import java.util.*;
public class BookingService {
    private static final Duration MIN = Duration.ofMinutes(15);
    private static final Duration MAX = Duration.ofHours(8).minusMinutes(25);
    private static final Duration BUFFER = Duration.ZERO;
    private final BookingRepository repository;
    public BookingService(BookingRepository repository) { this.repository = Objects.requireNonNull(repository); }
    private void validate(String room, LocalDateTime start, LocalDateTime end, LocalDateTime clockNow) {
        if (room == null || room.isBlank() || start == null || end == null || clockNow == null) throw new IllegalArgumentException("Missing input");
        if (start.isBefore(clockNow) || !end.isAfter(start)) throw new IllegalArgumentException("Invalid interval");
        Duration d = Duration.between(start,end);
        if (d.compareTo(MIN)<0 || d.compareTo(MAX)>0) throw new IllegalArgumentException("Invalid duration");
    }
    private boolean overlaps(Booking old, LocalDateTime start, LocalDateTime end) {
        return start.isBefore(old.end().plus(BUFFER)) && old.start().isBefore(end.plus(BUFFER));
    }
    private Optional<Booking> conflict(String room, LocalDateTime start, LocalDateTime end) {
        return repository.findByRoom(room).stream().filter(b -> overlaps(b,start,end)).findFirst();
    }
    public boolean isAvailable(String room, LocalDateTime start, LocalDateTime end, LocalDateTime clockNow) {
        validate(room,start,end,clockNow); return conflict(room,start,end).isEmpty();
    }
    public Booking book(String room, LocalDateTime start, LocalDateTime end, LocalDateTime clockNow) {
        validate(room,start,end,clockNow);
        conflict(room,start,end).ifPresent(b -> { throw new IllegalArgumentException("Conflict: " + b.id()); });
        Booking b = new Booking(UUID.randomUUID().toString(),room,start,end); repository.save(b); return b;
    }
}
