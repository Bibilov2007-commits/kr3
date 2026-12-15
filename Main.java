import java.util.*;
public class Main {
    public static void main(String[] args) throws InterruptedException {
        try {
            int pool=args.length==0?BatchProcessor.DEFAULT_POOL:Integer.parseInt(args[0]);
            List<Document> docs = new ArrayList<>();
            if (args.length<=1) for(int i=0;i<8;i++) docs.add(new Document("d"+i,i==2?"":"text"));
            else for(int i=1;i<args.length;i++) docs.add(new Document("d"+i,args[i]));
            long start=System.nanoTime(); var seq=new BatchProcessor(1,new DocumentProcessor()).processAll(docs); long seqMs=(System.nanoTime()-start)/1000000;
            start=System.nanoTime(); var par=new BatchProcessor(pool,new DocumentProcessor()).processAll(docs); long parMs=(System.nanoTime()-start)/1000000;
            System.out.println("Sequential: "+seqMs+" ms, success="+seq.successCount()+", errors="+seq.errorCount());
            System.out.println("Pool "+pool+": "+parMs+" ms, success="+par.successCount()+", errors="+par.errorCount()+", details="+par.errors());
        } catch(IllegalArgumentException e) { System.out.println("Error: "+e.getMessage()); }
    }
}
