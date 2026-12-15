# Диаграмма классов

```mermaid
classDiagram
 class BatchProcessor {
  -int poolSize
  -DocumentProcessor processor
  +processAll(List) BatchResult
 }
 class DocumentProcessor {
  +process(Document) ProcessingResult
 }
 class BatchResult {
  -AtomicInteger successCount
  -ConcurrentMap errors
  +registerSuccess()
  +registerError(String,String)
  +successCount() int
  +errorCount() int
  +errors() Map
 }
 class Document {
  +String id
  +String content
 }
 class ProcessingResult {
  +String id
  +int length
 }
 BatchProcessor --> DocumentProcessor
 BatchProcessor ..> BatchResult
 DocumentProcessor ..> Document
 DocumentProcessor ..> ProcessingResult
```

`Main` — точка запуска, `SelfCheck` — самостоятельная проверка; на диаграмме показаны предметные классы.
