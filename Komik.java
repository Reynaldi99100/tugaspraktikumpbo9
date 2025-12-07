public class Komik extends Produk {
    // ✅ Property baru
    private int jumlahHalaman;

    // ✅ Constructor dengan panggilan ke superclass
    public Komik(String judul, String penulis, int jumlahHalaman) {
        super(judul, penulis);          // ← memanggil constructor Produk
        this.jumlahHalaman = jumlahHalaman;
    }

    // ✅ Override method getInfoProduk()
    @Override
    public void getInfoProduk() {
        super.getInfoProduk();          // tampilkan judul & penulis dulu
        System.out.println("Jumlah Halaman: " + jumlahHalaman);
    }
}