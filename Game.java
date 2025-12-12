
package pbo9;


public class Game extends Produk {

    Game(String judul, String penulis) {
        super(judul, penulis);
    }

    void getInfoProduk() {
        System.out.println("Game: " + judul + ", Developer: " + penulis);
    }
}