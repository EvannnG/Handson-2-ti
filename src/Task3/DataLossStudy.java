package Task3;

public class DataLossStudy {
    public static void main(String[] args) {
        System.out.println("=== STUDI KASUS DATA LOSS ===");

        // Kasus 1: Sistem Penilaian
        System.out.println("1. Sistem Penilaian:");
        double nilaiAsli = 87.65;
        int nilaiHuruf = (int) nilaiAsli; // Data loss!

        System.out.println("Nilai asli: " + nilaiAsli);
        System.out.println("Nilai setelah casting ke int: " + nilaiHuruf);
        System.out.println("Data yang hilang: " + (nilaiAsli - nilaiHuruf));

        // Kasus 2: Populasi Negara
        System.out.println("\\n2. Data Populasi:");
        long populasiIndonesia = 273_523_615L; // 273 juta+
        int populasiInt = (int) populasiIndonesia; // Overflow!

        System.out.println("Populasi asli (long): " + populasiIndonesia);
        System.out.println("Populasi setelah casting ke int: " + populasiInt);

        // TODO: Buat 3 skenario lagi yang mendemonstrasikan data loss:
        // - Konversi mata uang (rupiah ke dollar dengan presisi)
        // - Pengukuran jarak GPS
        // - Perhitungan waktu dengan milidetik


        // Konversi mata uang (rupiah ke dollar dengan presisi
        double rupiah = 15_789.75; // Rp15.789,75
        int dollar = (int) (rupiah / 15_000); // anggap 1 USD = 15.000 IDR

        System.out.println("Rupiah asli: " + rupiah);
        System.out.println("Dollar hasil konversi (dibulatkan ke bawah): " + dollar);
        System.out.println("Data pecahan hilang: " + (rupiah / 15000 - dollar) + " USD");

        // Pengukuran jarak GPS
        System.out.println("\n4. Pengukuran Jarak GPS:");
        double jarakGPS = 12345.6789; // meter
        float jarakFloat = (float) jarakGPS; // presisi berkurang

        System.out.println("Jarak asli (double): " + jarakGPS);
        System.out.println("Jarak setelah casting ke float: " + jarakFloat);
        System.out.println("Perbedaan data: " + (jarakGPS - jarakFloat) + " meter");

        //Perhitungan waktu dengan milidetik
        System.out.println("\n5. Perhitungan Waktu:");
        long waktuMillis = 3_600_123L; // 1 jam + 123 ms
        int waktuDetik = (int) (waktuMillis / 1000); // konversi ke detik

        System.out.println("Waktu asli (ms): " + waktuMillis);
        System.out.println("Waktu setelah casting ke detik (int): " + waktuDetik);
        System.out.println("Data milidetik yang hilang: " + (waktuMillis - waktuDetik * 1000) + " ms");
    }
}
