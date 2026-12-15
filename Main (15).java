public class Main {
    public static void main(String[] args) {
        try {
            if (args.length != 0 && args.length != 4) throw new IllegalArgumentException("Usage: Main salary KPI rating years");
            var p = args.length==0 ? new EmployeePerformance(50000,80,5,5) : new EmployeePerformance(Double.parseDouble(args[0]),Double.parseDouble(args[1]),Integer.parseInt(args[2]),Integer.parseInt(args[3]));
            System.out.println(new BonusCalculator().calculate(p));
        } catch (IllegalArgumentException e) { System.out.println("Error: "+e.getMessage()); }
    }
}
