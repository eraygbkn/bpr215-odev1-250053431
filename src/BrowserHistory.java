//İki LinkedStack<String> ( backStack , forwardStack ) ve o anki sayfayı tutan String
//currentPage alanı olsun. Yapıcı, açılış sayfasını alsın.
//Metot Ne yapar?
//visit(String url)
//Adres null ise ya da https:// ile başlamıyorsa
//IllegalArgumentException fırlatır (yapıcıya
//verilen açılış sayfası da aynı kurala uymalı).
//Geçerliyse o anki sayfayı backStack 'e ekler,
//forwardStack 'i temizler, yeni sayfayı o anki sayfa
//yapar.
//boolean back()
//backStack boşsa hiçbir şey yapmadan false
//döndürür. Değilse o anki sayfayı forwardStack 'e
//ekler, backStack 'in tepesindeki sayfayı o anki
//sayfa yapar, true döndürür.
//boolean forward()
//back() 'in tersi.
//printState()
//O anki sayfayı ve iki yığının içeriğini tek satırda
//yazdırır.

public class BrowserHistory {
    private final LinkedStack<String> backStack;
    private final LinkedStack<String> forwardStack;
    private String currentPage;

    public BrowserHistory(String startPage) {
        validateUrl(startPage);
        this.backStack = new LinkedStack<>();
        this.forwardStack = new LinkedStack<>();
        this.currentPage = startPage;
    }

    public void visit(String url) {
        validateUrl(url);
        backStack.push(currentPage);
        forwardStack.clear();
        currentPage = url;
    }

    public boolean back() {
        if (backStack.isEmpty()) {
            return false;
        }
        forwardStack.push(currentPage);
        currentPage = backStack.pop();
        return true;
    }

    public boolean forward() {
        if (forwardStack.isEmpty()) {
            return false;
        }
        backStack.push(currentPage);
        currentPage = forwardStack.pop();
        return true;
    }

    public void printState() {
        System.out.println("Current: " + currentPage
                + " | Geri: " + backStack
                + " | İleri: " + forwardStack);
    }

    private void validateUrl(String url) {
        if (url == null || !url.startsWith("https://")) {
            throw new IllegalArgumentException("Geçersiz adres: https:// ile başlamalıdır.");
        }
    }
}
