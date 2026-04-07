public class MahasiswaBerprestasi23 {
    Mahasiswa23[] listMhs = new Mahasiswa23[5];
    int idx = 0;

    // Menambahkan objek mahasiswa ke array
    void tambah(Mahasiswa23 mhs) {
        listMhs[idx] = mhs;
        idx++;
    }

    // Menampilkan semua data mahasiswa
    void tampil() {
        for (int i = 0; i < idx; i++) {
            listMhs[i].tampilInformasi();
        }
    }

    // -------------------------------------------------------
    // 6.2 - Sequential Search berdasarkan IPK
    // -------------------------------------------------------
    int sequentialSearching(double cari) {
        int posisi = -1;
        for (int j = 0; j < listMhs.length; j++) {
            if (listMhs[j].ipk == cari) {
                posisi = j;
                break; // hentikan pencarian saat data ditemukan
            }
        }
        return posisi;
    }

    // Menampilkan posisi index hasil pencarian
    void tampilPoisisi(double x, int pos) {
        if (pos != -1) {
            System.out.println("data mahasiswa dengan IPK :" + x +
                    "  ditemukan pada indeks " + pos);
        } else {
            System.out.println("data " + x + " tidak ditemukan");
        }
    }

    // Menampilkan data mahasiswa hasil pencarian
    void tampilDataSearch(double x, int pos) {
        if (pos != -1) {
            System.out.println("nim\t : " + listMhs[pos].nim);
            System.out.println("nama\t : " + listMhs[pos].nama);
            System.out.println("kelas\t : " + listMhs[pos].kelas);
            System.out.println("ipk\t : " + x);
        } else {
            System.out.println("Data mahasiswa dengan IPK " + x + " tidak ditemukan");
        }
    }

    // -------------------------------------------------------
    // 6.3 - Binary Search berdasarkan IPK (rekursif)
    // Array harus sudah terurut ASC
    // -------------------------------------------------------
    int findBinarySearch(double cari, int left, int right) {
        int mid;
        if (right >= left) {
            mid = (left + right) / 2;
            if (cari == listMhs[mid].ipk) {
                return mid;
            } else if (listMhs[mid].ipk > cari) {
                return findBinarySearch(cari, left, mid - 1);
            } else {
                return findBinarySearch(cari, mid + 1, right);
            }
        }
        return -1;
    }
}