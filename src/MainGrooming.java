/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */

/**
 *
 * @author ratub
 */
import java.util.Scanner;

public class MainGrooming {
    public static void main(String[] args) {
        PetGrooming pg = new PetGrooming();
        Scanner input = new Scanner(System.in);
        int pilihan;

        do {
            System.out.println("\n=== Menu Pet Grooming ===");
            System.out.println("1. Tambah Data Hewan");
            System.out.println("2. Lihat Daftar Hewan");
            System.out.println("3. Grooming Hewan");
            System.out.println("4. Titip Hewan");
            System.out.println("5. Keluar");
            System.out.print("Pilih menu: ");
            pilihan = input.nextInt();
            input.nextLine();

            switch (pilihan) {
                case 1:
                    System.out.print("Masukkan nama hewan: ");
                    String name = input.nextLine();
                    System.out.print("Masukkan nama pemilik: ");
                    String owner = input.nextLine();
                    System.out.print("Masukkan jenis hewan: ");
                    String type = input.nextLine();
                    System.out.print("Masukkan umur hewan: ");
                    String age = input.nextLine();
                    Animal animal = new Animal(name, owner, type, age);
                    pg.tambahHewan(animal);
                    break;

                case 2:
                    pg.tampilkanHewan();
                    break;

                case 3:
                    pg.tampilkanHewan();
                    System.out.print("Pilih nomor hewan: ");
                    int idxGroom = input.nextInt() - 1;
                    pg.grooming(idxGroom);
                    break;

                case 4:
                    pg.tampilkanHewan();
                    System.out.print("Pilih nomor hewan: ");
                    int idxTitip = input.nextInt() - 1;
                    pg.titipHewan(idxTitip);
                    break;

                case 5:
                    System.out.println("Keluar dari program...");
                    break;

                default:
                    System.out.println("Pilihan tidak valid.");
            }
        } while (pilihan != 5);
    }
}