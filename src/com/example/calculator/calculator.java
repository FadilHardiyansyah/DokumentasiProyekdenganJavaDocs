package com.example.calculator;

/**
 * Kelas {@code calculator} menyediakan operasi dasar aritmetika
 * seperti penjumlahan, pengurangan, perkalian, dan pembagian.
 * 
 * <p>Setiap metode menerima dua bilangan bertipe {@code double}
 * dan mengembalikan hasil perhitungannya.</p>
 * 
 * @author Nama
 * @version 1.1
 */
public class calculator {

    /**
     * Menjumlahkan dua bilangan.
     *
     * @param bilanganPertama bilangan pertama yang akan dijumlahkan
     * @param bilanganKedua bilangan kedua yang akan dijumlahkan
     * @return hasil penjumlahan bilanganPertama dan bilanganKedua
     */
    public double tambah(double bilanganPertama, double bilanganKedua) {
        return bilanganPertama + bilanganKedua;
    }

    /**
     * Mengurangkan bilangan kedua dari bilangan pertama.
     *
     * @param bilanganPertama bilangan pertama
     * @param bilanganKedua bilangan kedua yang akan dikurangkan
     * @return hasil pengurangan bilanganPertama dikurangi bilanganKedua
     */
    public double kurang(double bilanganPertama, double bilanganKedua) {
        return bilanganPertama - bilanganKedua;
    }

    /**
     * Mengalikan dua bilangan.
     *
     * @param bilanganPertama bilangan pertama
     * @param bilanganKedua bilangan kedua
     * @return hasil perkalian bilanganPertama dan bilanganKedua
     */
    public double kali(double bilanganPertama, double bilanganKedua) {
        return bilanganPertama * bilanganKedua;
    }

    /**
     * Membagi bilangan pembilang dengan penyebut.
     *
     * @param pembilang bilangan yang akan dibagi
     * @param penyebut bilangan pembagi
     * @return hasil pembagian pembilang dibagi penyebut
     * @throws IllegalArgumentException jika penyebut bernilai nol
     */
    public double bagi(double pembilang, double penyebut) {
        if (penyebut == 0) {
            throw new IllegalArgumentException("Penyebut tidak boleh bernilai nol (0).");
        }
        return pembilang / penyebut;
    }
}
