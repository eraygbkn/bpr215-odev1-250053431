public interface SimpleQueue<T> {
    void enqueue(T item);

    // Throws NoSuchElementException when the queue is empty.
    T dequeue();

    // Throws NoSuchElementException when the queue is empty.
    T peek();

    boolean isEmpty();

    int size();
}
