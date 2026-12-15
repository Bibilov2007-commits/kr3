import java.util.*;
public class BookingRepository {
    private final List<Booking> bookings = new ArrayList<>();
    public void save(Booking b) { bookings.add(b); }
    public List<Booking> findByRoom(String roomId) { return bookings.stream().filter(b -> b.roomId().equals(roomId)).toList(); }
}
