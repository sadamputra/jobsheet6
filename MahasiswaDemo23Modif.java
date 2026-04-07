import java.util.Scanner;

public class MahasiswaDemo23Modif {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        // Soal 7: jumlah mahasiswa sesuai input keyboard
        System.out.print("Masukkan jumlah mahasiswa: ");
        int jumMhs = sc.nextInt();
        sc.nextLine(); // flush newline

        MahasiswaBerprestasi23Modif list = new MahasiswaBerprestasi23Modif(jumMhs);

        // Input data mahasiswa
        for (int i = 0; i < jumMhs; i++) {
            System.out.println("Masukkan Data Mahasiswa ke-" + (i + 1));
            System.out.print("NIM  : ");
            String nim = sc.nextLine();
            System.out.print("Nama : ");
            String nama = sc.nextLine();
            System.out.print("Kelas : ");
            String kelas = sc.nextLine();
            System.out.print("IPK  : ");
            String ip = sc.nextLine();
            double ipk = Double.parseDouble(ip);
            System.out.println("------------------------------");
            list.tambah(new Mahasiswa23(nim, nama, kelas, ipk));
        }

        list.tampil();

        // Sequential Search
        System.out.println("----------------------------------------------");
        System.out.println("Pencarian data");
        System.out.println("----------------------------------------------");
        System.out.print("masukkan ipk mahasiswa yang dicari: ");
        System.out.print("IPK: ");
        double cari = sc.nextDouble();

        System.out.println("menggunakan sequential searching");
        int pss = list.sequentialSearching(cari);
        list.tampilPoisisi(cari, pss);
        list.tampilDataSearch(cari, pss);

        // Binary Search
        System.out.println("----------------------------------------------");
        System.out.println("Pencarian data");
        System.out.println("----------------------------------------------");
        System.out.print("masukkan ipk mahasiswa yang dicari: ");
        System.out.print("IPK: ");
        double cari2 = sc.nextDouble();
        System.out.println("------------------------------");
        System.out.println("menggunakan binary search");
        System.out.println("------------------------------");
        int pss2 = list.findBinarySearch(cari2, 0, jumMhs - 1);
        list.tampilPoisisi(cari2, pss2);
        list.tampilDataSearch(cari2, pss2);

        sc.close();
    }
}