public class SelfCheck {
    static void check(String name, boolean ok) { if (!ok) throw new AssertionError(name); System.out.println("PASS: "+name); }
    static void rejects(String name, Runnable r) { try { r.run(); } catch (IllegalArgumentException e) { check(name,true); return; } throw new AssertionError(name); }
    public static void main(String[] args) {
        var c = new BonusCalculator();
        for (double[] x : new double[][]{{79.99,5000},{80,10000},{104.99,10000},{105,15000},{0,5000}}) {
            check("KPI "+x[0], c.calculate(new EmployeePerformance(100000,x[0],5,0))==x[1]);
        }
        check("rating",c.calculate(new EmployeePerformance(100000,80,4,0))==8000);
        check("years 4",c.calculate(new EmployeePerformance(100000,80,5,4))==10000);
        check("years 5",c.calculate(new EmployeePerformance(100000,80,5,5))==11000);
        check("zero salary",c.calculate(new EmployeePerformance(0,80,5,5))==0);
        rejects("negative salary",()->c.calculate(new EmployeePerformance(-1,80,5,0)));
        rejects("negative KPI",()->c.calculate(new EmployeePerformance(100,-1,5,0)));
        rejects("negative years",()->c.calculate(new EmployeePerformance(100,80,5,-1)));
        rejects("rating lower",()->c.calculate(new EmployeePerformance(100,80,0,0)));
        rejects("rating upper",()->c.calculate(new EmployeePerformance(100,80,6,0)));
        rejects("missing",()->c.calculate(null));
        rejects("NaN",()->c.calculate(new EmployeePerformance(100,Double.NaN,5,0)));
    }
}
