public class MainHewan {
    public static void main(String[] args) {
        // Contoh instansiasi
        HewanBerkakiDua ayam = new HewanBerkakiDua("Ayam");
        HewanBerkakiEmpat kucing = new HewanBerkakiEmpat("Kucing");
        HewanBerkakiEnam capung = new HewanBerkakiEnam("Capung");
        HewanBerkakiDelapan labaLaba = new HewanBerkakiDelapan("Laba-laba");

        // Tampilkan info
        ayam.info();
        kucing.info();
        capung.info();
        labaLaba.info();
    }
}