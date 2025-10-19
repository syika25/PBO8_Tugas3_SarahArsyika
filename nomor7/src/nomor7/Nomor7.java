/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package nomor7;

import java.util.Scanner;
/**
 *
 * @author SARAH ARSYIKA
 */
public class Nomor7 {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
        // TODO code application logic here
        
        Scanner sc = new Scanner(System.in);
        
        System.out.print("Masukkan banyak novel yang akan dicetak = ");
        int jNovel = sc.nextInt();
        
        System.out.print("Masukkan tebal novel  = ");
        int tNovel = sc.nextInt();
        
        int tLembar = jNovel * tNovel;
        int tDetik = tLembar;
        
        int hari = tDetik /  86400;
        int sisa = tDetik % 86400;
        
        int jam = sisa / 3600;
        sisa = sisa % 3600;
        
        int menit = sisa / 60;
        int detik = sisa % 60;
        
        System.out.println("===Hasil Hitung===");
        System.out.println("Total lembar yang dicetak = " + tLembar + " Lembar");
        System.out.println("Total Waktu yang dibutuhkan");
        System.out.println(hari + " hari " + jam + " jam " + menit + " menit " + detik + " detik");
    }
    
}
