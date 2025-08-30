public class DaftarMakanan {
    private String namaMakanan;
    private int harga;

    public DaftarMakanan(String namaMakanan, int harga) {
        this.namaMakanan = namaMakanan; 
        this.harga = harga;
    }

    public String getNamaMakanan() {
        return namaMakanan;
    }

    public int getHarga() {
        return harga;
    }

    public void setHarga(int hargaBaru) {
        if (hargaBaru >= 0) {
            // Cek harga dilakukan agar harga tidak menjadi minus//
            this.harga = hargaBaru;
        }
    }

    public void setNamaMakanan(String namaMakananBaru) {
        this.namaMakanan = namaMakananBaru;
    }
}


