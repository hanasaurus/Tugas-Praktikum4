/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */

/**
 *
 * @author HP
 */
public class MainApp {
    public static void main(String[] args) {
        // Polimorfisme: variabel bertipe BangunRuang bisa berisi Balok atau Kubus
        BangunRuang bangun1 = new Balok(5, 3, 2);
        BangunRuang bangun2 = new Kubus(4);

        System.out.println("=== BALOK ===");
        System.out.println("Volume Balok: " + bangun1.hitungVolume());
        System.out.println("Luas Permukaan Balok: " + bangun1.hitungLuasPermukaan());

        System.out.println("\n=== KUBUS ===");
        System.out.println("Volume Kubus: " + bangun2.hitungVolume());
        System.out.println("Luas Permukaan Kubus: " + bangun2.hitungLuasPermukaan());
    }
}
