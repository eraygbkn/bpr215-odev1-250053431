public class Main {
    public static void main(String[] args) {
        System.out.println("BPR215 Ödev 1 | Eray Göğebakan | 250053431");

        demonstrateBrowserHistory();
        demonstrateDownloads();
    }

    private static void demonstrateBrowserHistory() {
        BrowserHistory history = new BrowserHistory("https://home.example");
        history.printState();

        String[] pages = {
                "https://haber.example",
                "https://posta.example",
                "https://market.example",
                "https://metinler.example"
        };

        for (String page : pages) {
            history.visit(page);
            history.printState();
        }

        history.back();
        history.printState();
        history.back();
        history.printState();
        history.forward();
        history.printState();

        history.visit("https://yeni.example");
        history.printState();

        while (history.back()) {
            history.printState();
        }

        try {
            history.visit("http://invalid.example");
        } catch (IllegalArgumentException exception) {
            System.out.println(exception.getMessage());
        }
        history.printState();
    }

    private static void demonstrateDownloads() {
        DownloadManager manager = new DownloadManager();

        Download[] downloads = {
                new Download("eray.pdf", 12),
                new Download("dosya.zip", 20),
                new Download("kaysı.png", 8),
                new Download("veri.csv", 15),
                new Download("maymun.exe", 35),
                new Download("paket.tar", 25),
                new Download("linux.iso", 40),
                new Download("macOS.dmg", 30),
                new Download("lolhesaplarım.txt", 5)
        };

        for (int i = 0; i < 6; i++) {
            manager.add(downloads[i]);
            manager.printState();
        }

        for (int i = 0; i < 3; i++) {
            manager.processNext();
            manager.printState();
        }

        for (int i = 6; i < 9; i++) {
            manager.add(downloads[i]);
            manager.printState();
        }

        while (manager.getPendingMb() > 0) {
            manager.processNext();
            manager.printState();
        }

        manager.processNext();
        manager.printState();
    }
}
