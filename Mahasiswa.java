import java.util.ArrayList;

public class Mahasiswa {
    private String nim;
    private String nama;
    private ArrayList<Buku> daftarBuku = new ArrayList<>();

    public Mahasiswa(String nim, String nama) {
        this.nim = nim;
        this.nama = nama;
    }

    public void pinjam(Buku buku) {
        daftarBuku.add(buku);
    }

    public void cetak() {
        System.out.println("======================================================");
        System.out.println("NIM   : " + nim);
        System.out.println("Nama  : " + nama);
        System.out.println("------------------------------------------------------");
        System.out.println("| No |        ISBN        |           Judul          |");
        System.out.println("------------------------------------------------------");

        for (int i = 0; i < daftarBuku.size(); i++) {
            Buku b = daftarBuku.get(i);
            System.out.printf("| %-2d | %-18s | %-25s |\n",
                    (i + 1), b.getIsbn(), b.getJudul());
        }

        System.out.println("------------------------------------------------------");
    }
}
