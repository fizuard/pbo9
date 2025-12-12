/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package pbo9;

/**
 *
 * @author ASUS E1404GA
 */
public class Komik extends Produk {

    Komik(String judul, String penulis) {
        super(judul, penulis);
    }

    void getInfoProduk() {
        System.out.println("Komik: " + judul + ", Penulis: " + penulis);
    }
}