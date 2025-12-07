public class Games extends Produk {
    // ✅ Property baru
    private double waktuMain;  // dalam jam

    // ✅ Constructor
    public Games(String judul, String penulis, double waktuMain) {
        super(judul, penulis);
        this.waktuMain = waktuMain;
    }

    // ✅ Override getInfoProduk()
    @Override
    public void getInfoProduk() {
        super.getInfoProduk();
        System.out.println("Waktu Main: " + waktuMain + " jam");
    }
}