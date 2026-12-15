# Activity-диаграмма

```mermaid
flowchart TD
 A([Начало]) --> B{Размер пула 1–8 и список не null?}
 B -- нет --> X[Ошибка валидации]
 B -- да --> C[Создать фиксированный пул]
 C --> D[Создать и отправить Callable для каждого документа]
 D --> E{Есть следующий Future?}
 E -- да --> F{Future.get успешен?}
 F -- да --> G[registerSuccess]
 F -- ExecutionException --> H[registerError с индексом и id]
 G --> E
 H --> E
 E -- нет --> I[shutdown в finally]
 F -- InterruptedException --> I
 I --> Z([Конец])
 X --> Z
```
