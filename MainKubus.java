public class MainKubus {
    public static void main(String[] args) {
        Kubus kubus = new Kubus(4.0);
        System.out.println("Volume kubus: " + kubus.hitungVolume());

        // Menggunakan getter/setter
        kubus.setSisi(5.0);
        System.out.println("Volume kubus setelah ubah sisi: " + kubus.hitungVolume());
    }
}