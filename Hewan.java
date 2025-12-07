public class Hewan {
    protected String nama;
    protected int jumlahKaki;

    public Hewan(String nama, int jumlahKaki) {
        this.nama = nama;
        this.jumlahKaki = jumlahKaki;
    }

    public void info() {
        System.out.println("Nama: " + nama + ", Kaki: " + jumlahKaki);
    }

    // 👇 Tambahkan ini!
    public void makan() {
        System.out.println(nama + " sedang makan.");
    }
}