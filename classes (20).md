# Диаграмма классов

```mermaid
classDiagram
 class NotificationChannel {
  <<interface>>
  +supports(NotificationRequest) boolean
  +send(NotificationRequest) NotificationResult
 }
 class NotificationRequest {
  +String type
  +String recipient
  +String message
 }
 class NotificationResult {
  +boolean success
  +String detail
 }
 class NotificationService {
  -ChannelFactory factory
  +notify(NotificationRequest) NotificationResult
 }
 class ChannelFactory {
  -Map channels
  +get(String) NotificationChannel
  +standard() ChannelFactory
 }
 NotificationService --> ChannelFactory
 ChannelFactory o-- NotificationChannel
 NotificationChannel <|.. EmailChannel
 NotificationChannel <|.. SmsChannel
 NotificationChannel <|.. InternalChannel
 NotificationChannel <|.. PushChannel
 NotificationChannel ..> NotificationRequest
 NotificationChannel ..> NotificationResult
```

`Main` — точка запуска, `SelfCheck` — самостоятельная проверка; на диаграмме показаны предметные классы.
