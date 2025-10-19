/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package nomor2;

import java.io.*;
/**
 *
 * @author SARAH ARSYIKA
 */
public class Nomor2 {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) throws IOException {
        // TODO code application logic here
        
        DataInputStream input = new DataInputStream(System.in);
        
        String nama;
        double tBayar, diskon, tBelanja, bayar, kembalian;
        
        System.out.print("Nama : ");
        nama = input.readLine();
        
        System.out.print("Total belanjaan : ");
        tBelanja = Double.parseDouble(input.readLine());
        
        System.out.print("Diskon : ");
        diskon = Double.parseDouble(input.readLine());
        
        System.out.print("Byar : ");
        bayar = Double.parseDouble(input.readLine());
        
        tBayar = tBelanja - (tBelanja * diskon / 100);
        kembalian = bayar - tBayar;
        
        System.out.println("\n===Struk Pembayaran===");
        System.out.println("Nama            :" + nama);
        System.out.println("Total Belanja   : " +tBelanja);
        System.out.println("Diskon          : " + diskon + " %");
        System.out.println("Total Bayar     : " + tBayar);
        System.out.println("Uang Pembayaran : " + bayar);
        System.out.println("Kembalian       : " + kembalian);
    }
    
}
