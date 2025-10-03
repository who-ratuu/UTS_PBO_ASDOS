/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */

/**
 *
 * @author ratub
 */
import java.util.ArrayList;
public class PetGrooming {
    private ArrayList<Animal> animals = new ArrayList<>();

    public void tambahHewan(Animal animal) {
        animals.add(animal);
        System.out.println("Hewan berhasil ditambahkan.");
    }

    public void tampilkanHewan() {
        if (animals.isEmpty()) {
            System.out.println("Belum ada data hewan.");
        } else {
            System.out.println("Daftar Hewan:");
            for (int i = 0; i < animals.size(); i++) {
                System.out.print((i+1) + ". ");
                animals.get(i).showInfo();
            }
        }
    }

    public void grooming(int index) {
        if (index < 0 || index >= animals.size()) {
            System.out.println("Nomor hewan tidak valid.");
        } else {
            System.out.println("Hewan " + animals.get(index).name +
                               " Berhasil didaftarkan untuk layanan grooming.");
        }
    }

    public void titipHewan(int index) {
        if (index < 0 || index >= animals.size()) {
            System.out.println("Nomor hewan tidak valid.");
        } else {
            System.out.println("Hewan " + animals.get(index).name +
                               " Berhasil didaftarkan untuk penitipan.");
        }
    }
}