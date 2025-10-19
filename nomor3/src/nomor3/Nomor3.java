/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package nomor3;

import java.io.*;
import java.util.Scanner;
/**
 *
 * @author SARAH ARSYIKA
 */
public class Nomor3 {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) throws IOException {
        // TODO code application logic here
        
        // BufferedReader lebih cepat dan efisien, tapi hanya bisa baca teks saja,
        // jadi kalau mau pake tipe data lain harus diubah dulu secara manual.
        
        // Sedangkan Scanner lebih mudah digunakan karena bisa langsung membaca
        // berbagai tipe data, tapi lebih lambat.
        
        // contoh BufferedReader
        InputStreamReader isr = new InputStreamReader(System.in);
        BufferedReader br = new BufferedReader(isr);
        
        System.out.println("===Contoh BufferedReader===");
        
        System.out.print("Masukkan nama : ");
        String nama = br.readLine();
        
        System.out.print("Masukkan umur : ");
        int umur = Integer.parseInt(br.readLine());
        
        System.out.println("Nama saya adalah " + nama);
        System.out.println("Umur saya adalah " + umur);
        
        // contoh Scanner
        Scanner sc = new Scanner(System.in);
        
        System.out.println("===Contoh Scanner===");
        
        System.out.print("Masukkan nama : ");
        String n = sc.nextLine();
        
        System.out.print("Masukkan umur : ");
        int u = sc.nextInt();
        
        System.out.println("Nama saya adalah " + n);
        System.out.println("Umur saya adalah " + u);
    }
    
}
