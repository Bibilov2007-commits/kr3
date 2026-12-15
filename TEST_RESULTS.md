# Результаты реального запуска

Компиляция javac (JDK 21): успешна.

```text
PASS: pool 0
PASS: pool 9
PASS: pool 1
PASS: pool 8
PASS: variant pool 2
PASS: success
PASS: isolated errors
PASS: duplicate IDs not lost
PASS: deterministic
PASS: empty batch
PASS: null list
PASS: bad format
```

Пример Main:

```text
Sequential: 294 ms, success=7, errors=1
Pool 2: 162 ms, success=7, errors=1, details={2:d2=Invalid document}
```
