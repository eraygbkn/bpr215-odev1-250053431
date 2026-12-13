public interface SimpleQueue<T> {
    void enqueue(T item);

    // kuyruk boşsa NoSuchElementException when the queue is empty.
    T dequeue();

    // kuyruk boşsa NoSuchElementException when the queue is empty.
    T peek();

    boolean isEmpty();

    int size();
}
