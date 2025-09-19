package Task2;

import java.util.Scanner;

public class SimpleCalculator {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.println("=== KALKULATOR SEDERHANA ===");


        // Hitung dan tampilkan hasil operasi matematika
        // TODO: Implementasikan operasi berikut:
        // - Penjumlahan
        // - Pengurangan
        // - Perkalian
        // - Pembagian (perhatikan pembagian dengan nol)
        // - Modulus/sisa bagi


        //Penjumlahan
        System.out.print("Masukan angka pertama: ");
        double angka1 = scanner.nextDouble();

        System.out.print("Masukkan angka kedua: ");
        double angka2 = scanner.nextDouble();

        double hasil = angka1 + angka2;
        System.out.println("Hasil: " + hasil);



        //Pengurangan
        System.out.print("Masukan angka pertama: ");
        double angka3 = scanner.nextDouble();

        System.out.print("Masukkan angka kedua: ");
        double angka4 = scanner.nextDouble();

        Double hasil2 = angka3 - angka4;
        System.out.println("Hasil Pengurangan:" + hasil2);



        //Perkalian
        System.out.print("Masukan angka pertama: ");
        double angka5 = scanner.nextDouble();

        System.out.print("Masukkan angka kedua: ");
        double angka6 = scanner.nextDouble();

        double hasil3 = angka5 * angka6;
        System.out.println("Hasil Perkalian: " + hasil3);



        //Pembagian
        System.out.print("Masukan angka pertama: ");
        double angka7 = scanner.nextDouble();

        System.out.print("Masukkan angka kedua: ");
        double angka8 = scanner.nextDouble();

        if (angka8 != 0) {
            double hasil4 = angka7 / angka8;
            System.out.println("Hasil Pembagian: " + hasil);
        } else {
            System.out.println("Error: Pembagian dengan nol tidak diperbolehkan.");
        }


        System.out.print("Masukan angka pertama (bilangan bulat) : ");
        int a = scanner.nextInt();

        System.out.print("Masukan angka kedua (bilangan bulat) : ");
        int b = scanner.nextInt();

        if (b != 0) {
            int hasil5 = a % b;
            System.out.println("Sisa bagi (modulus): " + hasil5 );
        } else {
            System.out.println("Error: Modulus dengan nol tidak diperbolehkan.");
        }



        // Tampilkan hasil dengan format yang rapi
        System.out.println("\\n=== HASIL PERHITUNGAN ===");
        // Implementasi di sini...

        scanner.close();
    }
}
