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
class Kucing extends Hewan {

    Kucing(String nama) {
        this.nama = nama;
    }

    String display() {
        return "Nama hewan: " + nama;
    }
}