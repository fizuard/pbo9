
package pbo9;

public class Game2 extends Produk2 {
    int waktuMain;

    Game2(int waktuMain, String judul, String penulis) {
        super(judul, penulis);
        this.waktuMain = waktuMain;
    }

    void getInfoProduk() {
        System.out.println("Game: " + judul + ", Developer: " + penulis +
                           ", Waktu Main: " + waktuMain + " jam");
    }
}