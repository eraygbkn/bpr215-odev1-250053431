public interface SimpleStack<T> {
    void push(T item);

    // yığın boşsa NoSuchElementException when the stack is empty.
    T pop();

    // yığın boşsa NoSuchElementException when the stack is empty.
    T peek();

    boolean isEmpty();

    int size();
}
