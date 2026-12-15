import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.CsvSource;
import static org.junit.jupiter.api.Assertions.*;
class BonusCalculatorTest {
    private final BonusCalculator c = new BonusCalculator();
    private double bonus(double kpi,int rating,int years) { return c.calculate(new EmployeePerformance(100000,kpi,rating,years)); }
    @ParameterizedTest @CsvSource({"79.99,5000","80,10000","104.99,10000","105,15000","0,5000"})
    void kpiBoundaries(double kpi,double expected) { assertEquals(expected,bonus(kpi,5,0),0.001); }
    @Test void typical() { assertEquals(10000,bonus(90,5,0),0.001); }
    @Test void ratingFactor() { assertEquals(8000,bonus(80,4,0),0.001); }
    @Test void beforeFiveYears() { assertEquals(10000,bonus(80,5,4),0.001); }
    @Test void fiveYears() { assertEquals(11000,bonus(80,5,5),0.001); }
    @Test void zeroSalary() { assertEquals(0,c.calculate(new EmployeePerformance(0,80,5,5)),0.001); }
    @Test void negativeSalary() { assertThrows(IllegalArgumentException.class,()->c.calculate(new EmployeePerformance(-1,80,5,0))); }
    @Test void negativeKpi() { assertThrows(IllegalArgumentException.class,()->bonus(-1,5,0)); }
    @Test void negativeYears() { assertThrows(IllegalArgumentException.class,()->bonus(80,5,-1)); }
    @Test void ratingBelow() { assertThrows(IllegalArgumentException.class,()->bonus(80,0,0)); }
    @Test void ratingAbove() { assertThrows(IllegalArgumentException.class,()->bonus(80,6,0)); }
    @Test void nullPerformance() { assertThrows(IllegalArgumentException.class,()->c.calculate(null)); }
    @Test void nonFinite() { assertThrows(IllegalArgumentException.class,()->bonus(Double.NaN,5,0)); }
}
