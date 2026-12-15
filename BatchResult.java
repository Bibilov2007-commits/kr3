import java.util.*;
import java.util.concurrent.*;
import java.util.concurrent.atomic.AtomicInteger;
public class BatchResult {
    private final AtomicInteger successCount = new AtomicInteger();
    private final ConcurrentMap<String,String> errors = new ConcurrentHashMap<>();
    public void registerSuccess() { successCount.incrementAndGet(); }
    public void registerError(String key,String error) { errors.put(key,error); }
    public int successCount() { return successCount.get(); }
    public int errorCount() { return errors.size(); }
    public Map<String,String> errors() { return new TreeMap<>(errors); }
}
