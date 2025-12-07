public class Kucing extends Hewan {
    public Kucing(String nama) {
        super(nama, 4); // sesuaikan dengan konstruktor Hewan
    }

    public String display() {
        return "Nama kucing: " + nama;
    }
}
