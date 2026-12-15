public class DocumentProcessor {
    public ProcessingResult process(Document d) throws InterruptedException {
        if (d==null || d.id()==null || d.id().isBlank() || d.content()==null || d.content().isBlank()) throw new IllegalArgumentException("Invalid document");
        Thread.sleep(40);
        return new ProcessingResult(d.id(),d.content().length());
    }
}
