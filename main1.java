
package pbo9;


public class main1 {
    public static void main(String[] args) {
        System.out.println("Macam-macam hewan:");

        KakiDua h2 = new KakiDua();
        KakiEmpat h4 = new KakiEmpat();
        KakiEnam h6 = new KakiEnam();
        KakiDelapan h8 = new KakiDelapan();

        h2.info(); h6.info(); h4.info(); h8.info();

        System.out.println("\nContoh hewan:");
        System.out.print("Hewan berkaki dua: ");   h2.contoh();
        System.out.print("Hewan berkaki empat: "); h4.contoh();
        System.out.print("Hewan berkaki enam: ");  h6.contoh();
        System.out.print("Hewan berkaki delapan: "); h8.contoh();
    }
}