// LinkedStack<T> bu arayüzü bağlı düğümlerle gerçekleştirsin. Ders notunda Node
//sınıfı LinkedStack 'in içinde ( private static class ) yazılmıştı; bu ödevde onu
//value ve next alanlarıyla ayrı bir Node<T> sınıfı olarak kendi Node.java dosyasına
//taşıyın.
//İki metot daha ekleyin: clear() yığını tamamen boşaltsın; toString() elemanları
//tepeden alta doğru [c, b, a] biçiminde döndürsün, yığın boşsa [] döndürsün.
//Ders notlarında toString() yazılmadı: düğümleri top 'tan başlayıp next ile bir
//döngüde gezerek metni birleştirin
import java.util.NoSuchElementException;

public class LinkedStack<T> implements SimpleStack<T> {
    private Node<T> top;
    private int size;

    @Override
    public void push(T item) {
        Node<T> newNode = new Node<>(item);
        newNode.next = top;
        top = newNode;
        size++;
    }

    @Override
    public T pop() {
        if (isEmpty()) {
            throw new NoSuchElementException("Stack is empty");
        }
        T item = top.value;
        top = top.next;
        size--;
        return item;
    }

    @Override
    public T peek() {
        if (isEmpty()) {
            throw new NoSuchElementException("Stack is empty");
        }
        return top.value;
    }

    @Override
    public boolean isEmpty() {
        return size == 0;
    }

    @Override
    public int size() {
        return size;
    }

    public void clear() {
        top = null;
        size = 0;
    }

    @Override
    public String toString() {
        StringBuilder result = new StringBuilder("[");
        Node<T> current = top;
        boolean first = true;

        while (current != null) {
            if (!first) {
                result.append(", ");
            }
            result.append(current.value);
            first = false;
            current = current.next;
        }

        result.append("]");
        return result.toString();
    }
}
