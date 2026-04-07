public class Mahasiswa23 {
    String nim;
    String nama;
    String kelas;
    double ipk;

    // Constructor default
    Mahasiswa23() {
    }

    // Constructor berparameter
    Mahasiswa23(String nm, String name, String kls, double ip) {
        this.nim   = nm;
        this.nama  = name;
        this.kelas = kls;
        this.ipk   = ip;
    }

    // Menampilkan semua atribut mahasiswa
    void tampilInformasi() {
        System.out.println("Nama: "  + nama);
        System.out.println("NIM: "   + nim);
        System.out.println("Kelas: " + kelas);
        System.out.println("IPK: "   + ipk);
        System.out.println("--------------------------");
    }
}