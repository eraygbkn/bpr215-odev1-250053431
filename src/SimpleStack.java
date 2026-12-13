public interface SimpleStack<T> {
    void push(T item);

    // Throws NoSuchElementException when the stack is empty.
    T pop();

    // Throws NoSuchElementException when the stack is empty.
    T peek();

    boolean isEmpty();

    int size();
}
