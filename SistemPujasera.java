public class SistemPujasera {
    private DaftarMakanan[] daftarMenu;
    private int jumlahData;

    public SistemPujasera(int kapasitas) {
        daftarMenu = new DaftarMakanan[kapasitas];
        jumlahData = 0;
    }

    public void tambahMakanan(String nama, int harga) {
        if (jumlahData < daftarMenu.length) {
            daftarMenu[jumlahData] = new DaftarMakanan(nama, harga);
            jumlahData++;
            System.out.println("Makanan " + nama + " berhasil ditambahkan.");
        } else {
            System.out.println("Tidak dapat menambah makanan, kapasitas makanan penuh.");
        }
    }

    public void tampilkanMenuMakanan() {
        if (jumlahData == 0) {
            //Sebagai checker jika belum ada makanan yang diinput sama sekali//
            System.out.println("Tidak ada makanan di dalam daftar.");
            return;
        } 

        System.out.println("\n Daftar Menu Pujasera");
        for (int i = 0; i < jumlahData; i++) {
            DaftarMakanan m = daftarMenu[i];
            System.out.println((i + 1) + ". " + m.getNamaMakanan() + " - Rp. " + m.getHarga());
        }
    }

    public void ubahHarga(String nama, int hargaBaru) {
        boolean temu = false;
        for (int i = 0; i < jumlahData; i++) {
            if (daftarMenu[i].getNamaMakanan().equalsIgnoreCase(nama)) {
                daftarMenu[i].setHarga(hargaBaru);
                System.out.println("Harga dari " + nama + " berhasil diubah.");
                temu = true;
                break;
            }
        }

        if (!temu) {
            System.out.println("Makanan " + nama + " tidak ditemukan.");
        }
    }
}
