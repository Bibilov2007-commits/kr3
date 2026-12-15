# Результаты реального запуска

Компиляция javac (JDK 21): успешна.

```text
PASS: email
PASS: sms
PASS: internal
PASS: push min
PASS: push max
PASS: push too long
PASS: empty
PASS: format
PASS: unknown
PASS: null
PASS: empty message
PASS: repeated allowed
PASS: injected channel
```

Пример Main:

```text
NotificationResult[success=true, detail=Simulated push delivery to device_1]
```
