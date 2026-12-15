# Диаграмма классов

```mermaid
classDiagram
 class Booking {
  +String id
  +String roomId
  +LocalDateTime start
  +LocalDateTime end
  +duration() Duration
 }
 class BookingRepository {
  +save(Booking)
  +findByRoom(String) List
 }
 class BookingService {
  -BookingRepository repository
  -validate()
  -overlaps() boolean
  -conflict() Optional
  +isAvailable() boolean
  +book() Booking
 }
 BookingService --> BookingRepository
 BookingRepository o-- Booking
```

`Main` — точка запуска, `SelfCheck` — самостоятельная проверка; на диаграмме показаны предметные классы.
