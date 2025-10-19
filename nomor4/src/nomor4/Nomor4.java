/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package nomor4;

import java.util.Scanner;
/**
 *
 * @author SARAH ARSYIKA
 */
public class Nomor4 {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
        // TODO code application logic here
        
        Scanner sc = new Scanner(System.in);
        
        System.out.println("===Menghitung Gaya Sentripetal===");
        
        System.out.print("Masukkan massa (kg) = ");
        double m = sc.nextDouble();
        
        System.out.print("Masukkan kecepatan (m/s) = ");
        double v = sc.nextDouble();
        
        System.out.print("Masukkan jari-jari (m) = ");
        double r = sc.nextDouble();
        
        double fc = (m * v * v) / r;
        
        System.out.println("Gaya sentripetal (Fc) = " + fc + " newton");
    }
    
}
