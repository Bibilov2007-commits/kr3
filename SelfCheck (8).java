public class SelfCheck {
    static void check(String name, boolean ok) { if (!ok) throw new AssertionError(name); System.out.println("PASS: "+name); }
    static void rejects(String name, Runnable r) { try { r.run(); } catch (IllegalArgumentException e) { check(name,true); return; } throw new AssertionError(name); }
    public static void main(String[] args) {
        var r = new BookingRepository(); var s = new BookingService(r);
        var now = java.time.LocalDateTime.parse("2026-01-01T10:00"); var a = now.plusHours(1);
        var b = s.book("A",a,a.plusHours(1),now);
        check("typical",b.duration().toMinutes()==60);
        check("touching",s.isAvailable("A",a.plusHours(1),a.plusHours(2),now));
        check("overlap",!s.isAvailable("A",a.plusMinutes(5),a.plusMinutes(25),now));
        rejects("conflict",()->s.book("A",a,a.plusHours(1),now));
        check("different room",s.isAvailable("B",a,a.plusHours(1),now));
        check("min 15",s.isAvailable("B",a,a.plusMinutes(15),now));
        rejects("below min",()->s.isAvailable("B",a,a.plusMinutes(14),now));
        check("max 455",s.isAvailable("B",a,a.plusMinutes(455),now));
        rejects("above max",()->s.isAvailable("B",a,a.plusMinutes(456),now));
        rejects("past",()->s.isAvailable("B",now.minusMinutes(1),a,now));
        rejects("null",()->s.isAvailable(null,a,a.plusHours(1),now));
        rejects("end equals start",()->s.isAvailable("B",a,a,now));
        var late = now.withHour(23); s.book("C",late,late.plusHours(2),now);
        check("midnight",!s.isAvailable("C",late.plusHours(1),late.plusHours(3),now));
        check("availability read only",r.findByRoom("B").isEmpty());
        try { java.time.LocalDateTime.parse("bad"); throw new AssertionError(); } catch(java.time.DateTimeException e) { check("invalid format",true); }
    }
}
