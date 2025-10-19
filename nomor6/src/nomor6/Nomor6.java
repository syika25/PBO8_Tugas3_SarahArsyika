/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package nomor6;

import java.util.Scanner;
/**
 *
 * @author SARAH ARSYIKA
 */
public class Nomor6 {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
        // TODO code application logic here
        
        Scanner sc = new Scanner(System.in);
        
        System.out.println("===Menghitung selisih waktu===");
        
        System.out.println("Waktu Pertama");
        System.out.print("Masukkan jam pertama = ");
        int j1 = sc.nextInt();
        
        System.out.print("Masukkan menit pertama = ");
        int m1 = sc.nextInt();
        
        System.out.print("Masukkan detik pertama = ");
        int d1 = sc.nextInt();
        
        System.out.println("Waktu kedua");
        System.out.print("Masukkan jam kedua = ");
        int j2 = sc.nextInt();
        
        System.out.print("Masukkan menit kedua = ");
        int m2 = sc.nextInt();
        
        System.out.print("Masukkan detik kedua = ");
        int d2 = sc.nextInt();
        
        int td1 = (j1 * 3600) + (m1 * 60) + d1;
        int td2 = (j2 * 3600) + (m2 * 60) + d2;
        
        if(td1 > td2){
            int temp = td1;
            td1 = td2;
            td2 = temp;
        }
        int selisihD = td2 - td1;
        
        int jSelisih = selisihD / 3600;
        int mSelisih = (selisihD % 3600) / 60;
        int dSelisih = selisihD % 60;
        
        System.out.println("Selisih waktu");
        System.out.println(jSelisih + " jam " + mSelisih + " menit " + dSelisih + " detik");
    }
    
}
