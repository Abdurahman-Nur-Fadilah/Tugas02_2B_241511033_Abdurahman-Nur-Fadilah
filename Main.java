import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        System.out.println("Masukkan kapasitas maksimal menu kantin : ");
        int kapasitas = input.nextInt();
        input.nextLine();

        SistemPujasera kantin = new SistemPujasera(kapasitas);
        int pilihan;

        do {
            System.out.println("\n=== MENU KANTIN ===");
            System.out.println("1. Tambah Makanan Baru");
            System.out.println("2. Tampilkan Daftar Makanan");
            System.out.println("3. Ubah Harga Makanan");
            System.out.println("4. Keluar");
            System.out.print("Pilih menu (1-4): ");
            pilihan = input.nextInt();
            input.nextLine();

            switch (pilihan) {
                case 1:
                    System.out.println("Nama Makanan");
                    String nama = input.nextLine();
                    System.out.println("Harga");
                    int harga = input.nextInt();
                    input.nextLine();
                    kantin.tambahMakanan(nama, harga);
                    break;
                case 2:
                    kantin.tampilkanMenuMakanan();
                    break;
                case 3:
                    System.out.println("Masukkan Nama Makanan yang Ingin Diubah Harganya");
                    String namaUbah = input.nextLine();
                    System.out.println("Masukkan Harga Baru");
                    int hargaBaru = input.nextInt();
                    input.nextLine();
                    kantin.ubahHarga(namaUbah, hargaBaru);
                    break;
                case 4:
                    System.out.println("Berhasil Keluar");
                    break;
                default:
                    System.out.println("Pilihan tidak valid! silahkan input yang benar");
            }
        } while (pilihan != 4);

        input.close();
    }
}
