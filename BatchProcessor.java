import java.util.*;
import java.util.concurrent.*;
public class BatchProcessor {
    private static final int MAX_POOL = 8;
    public static final int DEFAULT_POOL = MAX_POOL * 25 / 100;
    private final int poolSize;
    private final DocumentProcessor processor;
    public BatchProcessor(int poolSize, DocumentProcessor processor) {
        if (poolSize<1 || poolSize>MAX_POOL || processor==null) throw new IllegalArgumentException("Invalid pool or processor");
        this.poolSize=poolSize; this.processor=processor;
    }
    public BatchResult processAll(List<Document> docs) throws InterruptedException {
        if (docs==null) throw new IllegalArgumentException("Missing documents");
        List<Document> input = new ArrayList<>(docs);
        ExecutorService executor = Executors.newFixedThreadPool(poolSize);
        BatchResult result = new BatchResult();
        try {
            List<Future<ProcessingResult>> futures = new ArrayList<>();
            for (Document d : input) { Callable<ProcessingResult> task = () -> processor.process(d); futures.add(executor.submit(task)); }
            for (int i=0;i<futures.size();i++) {
                try { futures.get(i).get(); result.registerSuccess(); }
                catch (ExecutionException e) { Document d=input.get(i); result.registerError(i+":"+(d==null?"null":d.id()),String.valueOf(e.getCause().getMessage())); }
            }
            return result;
        } finally {
            executor.shutdown();
            if (!executor.isTerminated()) executor.shutdownNow();
        }
    }
}
