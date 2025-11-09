package com.example.calculator;

/**
 * Kelas {@code main} digunakan untuk menjalankan contoh penggunaan kelas {@link calculator}.
 * <p>
 * Program ini menampilkan hasil operasi aritmetika sederhana ke layar konsol.
 * </p>
 * 
 * @author Nama
 * @version 1.1
 */
public class main {

    /**
     * Metode utama untuk menjalankan program kalkulator.
     * 
     * @param args argumen baris perintah (tidak digunakan dalam contoh ini)
     */
    public static void main(String[] args) {
        calculator kalkulator = new calculator();

        System.out.println("5 + 3 = " + kalkulator.tambah(5, 3));
        System.out.println("15 / 3 = " + kalkulator.bagi(15, 3));
    }
}
