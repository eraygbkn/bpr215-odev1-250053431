//CircularArrayQueue<T> bu arayüzü dairesel bir diziyle gerçekleştirsin. Alanlar:
//Object[] elements , int head , int tail , int size . Parametresiz yapıcı diziyi 4
//kapasiteyle oluştursun. Ders notundaki koddan farklı olarak dizi büyüyeceği için
//elements alanı final olmamalı ve dizi dolunca IllegalStateException
//fırlatılmamalı.
//Dizi dolduğunda kapasite iki katına çıksın. Taşırken elemanları baştan ( head 'den)
//başlayarak yeni dizinin 0. kutusundan itibaren sırayla kopyalayın ve head 'i 0, tail 'i
//size yapın. Bu kopyalamayı bir döngüyle kendiniz yazın.
//toString() elemanları baştan sona [a, b, c] biçiminde döndürsün, kuyruk boşsa
//[] döndürsün ( head 'den başlayıp size kadar eleman gezen bir döngüyle; bu döngü
//sınıfın içinde olduğu için aşağıdaki "gezme işlemi yok" kuralıyla çelişmez). Bir de
//capacity() metodu dizinin uzunluğunu döndürsün (izleme için).
import java.util.NoSuchElementException;

public class CircularArrayQueue<T> implements SimpleQueue<T> {
    private Object[] elements;
    private int head;
    private int tail;
    private int size;

    public CircularArrayQueue() {
        this.elements = new Object[4];
        this.head = 0;
        this.tail = 0;
        this.size = 0;
    }

    @Override
    public void enqueue(T item) {
        if (size == elements.length) {
            Object[] expanded = new Object[elements.length * 2];
            for (int i = 0; i < size; i++) {
                expanded[i] = elements[(head + i) % elements.length];
            }
            elements = expanded;
            head = 0;
            tail = size;
        }

        elements[tail] = item;
        tail = (tail + 1) % elements.length;
        size++;
    }

    @Override
    public T dequeue() {
        if (isEmpty()) {
            throw new NoSuchElementException("kuyruk boş.");
        }

        @SuppressWarnings("unchecked")
        T item = (T) elements[head];
        elements[head] = null;
        head = (head + 1) % elements.length;
        size--;

        if (size == 0) {
            head = 0;
            tail = 0;
        }
        return item;
    }

    @Override
    public T peek() {
        if (isEmpty()) {
            throw new NoSuchElementException("kuyruk boş.");
        }
        @SuppressWarnings("unchecked")
        T item = (T) elements[head];
        return item;
    }

    @Override
    public boolean isEmpty() {
        return size == 0;
    }

    @Override
    public int size() {
        return size;
    }

    public int capacity() {
        return elements.length;
    }
// toString() elemanları baştan sona [a, b, c] biçiminde döndürsün, kuyruk boşsa
// [] döndürsün ( head 'den başlayıp size kadar eleman gezen bir döngüyle; bu döngü sınıfın içinde olduğu için aşağıdaki "gezme işlemi yok" kuralıyla çelişmez). Bir de capacity() metodu dizinin uzunluğunu döndürsün (izleme için).
    @Override
    public String toString() {
        StringBuilder result = new StringBuilder("[");

        for (int i = 0; i < size; i++) {
            if (i > 0) {
                result.append(", ");
            }
            result.append(elements[(head + i) % elements.length]);
        }

        result.append("]");
        return result.toString();
    }
}
