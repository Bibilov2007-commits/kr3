public class Main {
    public static void main(String[] args) {
        if (args.length!=0 && args.length!=3) { System.out.println("Usage: Main type recipient message"); return; }
        var r = args.length==0 ? new NotificationRequest("PUSH","device_1","Hello") : new NotificationRequest(args[0],args[1],args[2]);
        System.out.println(new NotificationService(ChannelFactory.standard()).notify(r));
    }
}
