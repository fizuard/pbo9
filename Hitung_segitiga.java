/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package pbo9;

class Hitung_segitiga extends Segitiga {
    Hitung_segitiga(double alas, double tinggi) {
        this.alas = alas;
        this.tinggi = tinggi;
    }

    void tampil() {
        System.out.println("Luas Segitiga = " + hitungLuas());
    }
}