public class SelfCheck {
    static void check(String name, boolean ok) { if (!ok) throw new AssertionError(name); System.out.println("PASS: "+name); }
    static void rejects(String name, Runnable r) { try { r.run(); } catch (IllegalArgumentException e) { check(name,true); return; } throw new AssertionError(name); }
    public static void main(String[] args) {
        var s = new NotificationService(ChannelFactory.standard());
        check("email",s.notify(new NotificationRequest("EMAIL","a@example.com","Hi")).success());
        check("sms",s.notify(new NotificationRequest("SMS","+79991234567","Hi")).success());
        check("internal",s.notify(new NotificationRequest("INTERNAL","user_1","Hi")).success());
        check("push min",s.notify(new NotificationRequest("PUSH","a","Hi")).success());
        check("push max",s.notify(new NotificationRequest("PUSH","a".repeat(25),"Hi")).success());
        check("push too long",!s.notify(new NotificationRequest("PUSH","a".repeat(26),"Hi")).success());
        check("empty",!s.notify(new NotificationRequest("PUSH","","Hi")).success());
        check("format",!s.notify(new NotificationRequest("EMAIL","bad","Hi")).success());
        check("unknown",!s.notify(new NotificationRequest("FAX","123","Hi")).success());
        check("null",!s.notify(null).success());
        check("empty message",!s.notify(new NotificationRequest("PUSH","a"," ")).success());
        check("repeated allowed",s.notify(new NotificationRequest("PUSH","a","Hi")).success());
        NotificationChannel stub = new NotificationChannel() {
            public boolean supports(NotificationRequest r) { return true; }
            public NotificationResult send(NotificationRequest r) { return new NotificationResult(true,"stub"); }
        };
        check("injected channel",new NotificationService(new ChannelFactory(java.util.Map.of("TEST",stub))).notify(new NotificationRequest("TEST","x","Hi")).detail().equals("stub"));
    }
}
