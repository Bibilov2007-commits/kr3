# Activity-диаграмма

```mermaid
flowchart TD
 A([Начало]) --> B[Получить NotificationRequest]
 B --> C{Все поля заполнены?}
 C -- нет --> X[Вернуть ошибку]
 C -- да --> D[Найти канал в ChannelFactory]
 D --> E{Канал существует?}
 E -- нет --> X
 E -- да --> F{supports: адресат допустим?}
 F -- нет --> X
 F -- да --> G[Вызвать send через NotificationChannel]
 G --> H[Вернуть NotificationResult]
 H --> Z([Конец])
 X --> Z
```
