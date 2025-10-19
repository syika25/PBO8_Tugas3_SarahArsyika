/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package nomor5;

import java.io.*;
/**
 *
 * @author SARAH ARSYIKA
 */
public class Nomor5 {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) throws IOException {
        // TODO code application logic here
        
        InputStreamReader isr = new InputStreamReader(System.in);
        BufferedReader br = new BufferedReader(isr);
        
        System.out.println("===Menghitung Total Buah===");
        
        System.out.print("Masukkan jumlah buah mangga yang dibeli = ");
        int mangga = Integer.parseInt(br.readLine());
        
        System.out.print("Masukkan jumlah tetangga yang menerima jambu = ");
        int tetangga = Integer.parseInt(br.readLine());
        
        System.out.print("Masukkan jumlah jambu per-tetangga = ");
        int jambuPT = Integer.parseInt(br.readLine());
        
        int tJambu = tetangga * jambuPT;
        
        System.out.print("Masukkan jumlah buah mangga busuk = ");
        int mBusuk = Integer.parseInt(br.readLine());
        
        int tMangga = mangga - mBusuk;
        int tBuah = tMangga + tJambu;
        
        System.out.println("Total Mangga = " + tMangga + " pcs");
        System.out.println("Total Jambu = " + tJambu + " pcs");
        System.out.println("Total buah = " + tBuah + " pcs");
    }
    
}
