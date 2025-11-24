import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Masukkan NIM  : ");
        String nim = sc.nextLine();

        System.out.print("Masukkan Nama : ");
        String nama = sc.nextLine();

        Mahasiswa mhs = new Mahasiswa(nim, nama);

        while (true) {
            System.out.print("Masukkan ISBN Buku  : ");
            String isbn = sc.nextLine();

            System.out.print("Masukkan Judul Buku : ");
            String judul = sc.nextLine();

            Buku buku = new Buku(isbn, judul);
            mhs.pinjam(buku);

            System.out.print("Tambah buku lagi? (y/n): ");
            String lagi = sc.nextLine();

            if (!lagi.equalsIgnoreCase("y")) break;
        }

        System.out.println();
        mhs.cetak();
    }
}
