public class BonusCalculator {
    private static final double KPI_BASE = 80.0;
    private static final double KPI_HIGH = KPI_BASE + 25.0;
    public double calculate(EmployeePerformance p) {
        if (p == null || !Double.isFinite(p.salary()) || !Double.isFinite(p.kpiPercent()) || p.salary()<0 || p.kpiPercent()<0 || p.rating()<1 || p.rating()>5 || p.years()<0)
            throw new IllegalArgumentException("Invalid performance");
        double rate = p.kpiPercent() >= KPI_HIGH ? 0.15 : p.kpiPercent() >= KPI_BASE ? 0.10 : 0.05;
        double ratingFactor = p.rating()/5.0;
        double yearsFactor = p.years() >= 5 ? 1.10 : 1.0;
        return Math.round(p.salary()*rate*ratingFactor*yearsFactor*100.0)/100.0;
    }
}
