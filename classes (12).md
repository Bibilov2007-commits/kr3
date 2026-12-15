# Диаграмма классов

```mermaid
classDiagram
 class EmployeePerformance {
  +double salary
  +double kpiPercent
  +int rating
  +int years
 }
 class BonusCalculator {
  -double KPI_BASE
  -double KPI_HIGH
  +calculate(EmployeePerformance) double
 }
 class BonusCalculatorTest {
  +kpiBoundaries()
  +typical()
  +negativeSalary()
  +negativeKpi()
  +ratingAbove()
 }
 BonusCalculatorTest ..> BonusCalculator : tests
 BonusCalculator ..> EmployeePerformance
```

`Main` — точка запуска, `SelfCheck` — самостоятельная проверка; на диаграмме показаны предметные классы.
