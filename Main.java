// Nama  : Hardiyanto Jaya Pranata
// NIM   : 255150701111015
// Kelas : TI-b
public class Main {
    public static void main(String[] args) {

        System.out.println("===== Manusia =====");
        Manusia m1 = new Manusia("A", "111", true, true);
        Manusia m2 = new Manusia("B", "222", false, true);
        Manusia m3 = new Manusia("C", "333", true, false);

        System.out.println(m1 + "\n");
        System.out.println(m2 + "\n");
        System.out.println(m3 + "\n");

        System.out.println("===== Mahasiswa =====");
        MahasiswaFILKOM s1 = new MahasiswaFILKOM("165150200111100", 2.9, "D", "444", true, false);
        MahasiswaFILKOM s2 = new MahasiswaFILKOM("165150400111101", 3.4, "E", "555", false, false);
        MahasiswaFILKOM s3 = new MahasiswaFILKOM("165150700111102", 3.8, "F", "666", true, false);

        System.out.println(s1 + "\n");
        System.out.println(s2 + "\n");
        System.out.println(s3 + "\n");

        System.out.println("===== Pekerja =====");
        Pekerja p1 = new Pekerja(1000, 2022, 1, 1, "G", "777", true, true);
        p1.setJumlahAnak(2);

        Pekerja p2 = new Pekerja(2000, 2017, 1, 1, "H", "888", true, true);

        Pekerja p3 = new Pekerja(3000, 2000, 1, 1, "I", "999", true, true);
        p3.setJumlahAnak(10);

        System.out.println(p1 + "\n");
        System.out.println(p2 + "\n");
        System.out.println(p3 + "\n");

        System.out.println("===== Manager =====");
        Manager mgr = new Manager("HRD", 7500, 2010, 1, 1, "J", "1010", true, true);

        System.out.println(mgr);
    }
}