public class DownloadManager {
    private final CircularArrayQueue<Download> downloadQueue = new CircularArrayQueue<>();
    private int pendingMb;

    public void add(Download download) {
        throw new UnsupportedOperationException("TODO");
    }

    public void processNext() {
        throw new UnsupportedOperationException("TODO");
    }

    public int getPendingMb() {
        throw new UnsupportedOperationException("TODO");
    }

    public void printState() {
        throw new UnsupportedOperationException("TODO");
    }
}
