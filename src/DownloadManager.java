//DownloadManager sınıfı
//Download sınıfı: fileName ( String , boş olamaz) ve sizeMb ( int , sıfırdan büyük).
//Kurallara uymayan bir değer verilirse yapıcı IllegalArgumentException fırlatsın.
//toString() olsun.
//DownloadManager bir CircularArrayQueue<Download> ve bekleyen toplam boyutu
//tutan int pendingMb alanı tutsun.
//add(Download download) : kuyruğa ekler ve pendingMb 'yi artırır.
//processNext() : sıradaki indirmeyi kuyruktan çıkarıp "rapor.pdf indirildi (12
//MB)" gibi yazdırır ve pendingMb 'yi azaltır. Kuyruk boşsa "Bekleyen indirme yok."
//yazar.
//getPendingMb() : bekleyen toplam boyutu döndürür. Toplamı her seferinde kuyruğu
//gezerek hesaplamayın; kuyruğumuzda gezme işlemi yok. Toplamı ekleme ve çıkarmada
//güncelleyin.
//printState() : kuyruğun içeriğini, size() , capacity() ve bekleyen toplamı tek
//satırda yazdırır

import java.util.NoSuchElementException;

public class DownloadManager {
    private final CircularArrayQueue<Download> downloadQueue = new CircularArrayQueue<>();
    private int pendingMb;

    public void add(Download download) {
        if (download == null) {
            throw new IllegalArgumentException("İndirme boş!.");
        }
        downloadQueue.enqueue(download);
        pendingMb += download.getSizeMb();
    }

    public void processNext() {
        if (downloadQueue.isEmpty()) {
            System.out.println("indirme yok.");
            return;
        }

        Download download;
        try {
            download = downloadQueue.dequeue();
        } catch (NoSuchElementException exception) {
            System.out.println("kuyruk boş.");
            return;
        }

        pendingMb -= download.getSizeMb();
        System.out.println(download.getFileName() + " indirildi (" + download.getSizeMb() + " MB)");
    }

    public int getPendingMb() {
        return pendingMb;
    }

    public void printState() {
        System.out.println("İndirme kuyruğu: " + downloadQueue
                + " | büyüklük: " + downloadQueue.size()
                + " | kapasite: " + downloadQueue.capacity()
                + " | Bekleyen MB: " + pendingMb);
    }
}
