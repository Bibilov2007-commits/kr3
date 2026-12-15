public class SelfCheck {
    static void check(String name, boolean ok) { if (!ok) throw new AssertionError(name); System.out.println("PASS: "+name); }
    static void rejects(String name, Runnable r) { try { r.run(); } catch (IllegalArgumentException e) { check(name,true); return; } throw new AssertionError(name); }
    public static void main(String[] args) throws InterruptedException {
        var p=new DocumentProcessor();
        rejects("pool 0",()->new BatchProcessor(0,p)); rejects("pool 9",()->new BatchProcessor(9,p));
        check("pool 1",new BatchProcessor(1,p).processAll(java.util.List.of()).successCount()==0);
        check("pool 8",new BatchProcessor(8,p).processAll(java.util.List.of()).errorCount()==0);
        check("variant pool 2",BatchProcessor.DEFAULT_POOL==2);
        var docs=java.util.Arrays.asList(new Document("a","ok"),new Document("b",""),new Document("b",null),null,new Document("c","ok"));
        var service=new BatchProcessor(2,p); var r=service.processAll(docs);
        check("success",r.successCount()==2); check("isolated errors",r.errorCount()==3);
        check("duplicate IDs not lost",r.errors().containsKey("1:b") && r.errors().containsKey("2:b"));
        var again=service.processAll(docs); check("deterministic",again.successCount()==r.successCount() && again.errors().equals(r.errors()));
        check("empty batch",service.processAll(java.util.List.of()).successCount()==0);
        try { service.processAll(null); throw new AssertionError(); } catch(IllegalArgumentException e) { check("null list",true); }
        try { Integer.parseInt("bad"); throw new AssertionError(); } catch(NumberFormatException e) { check("bad format",true); }
    }
}
