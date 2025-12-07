public class MainProduk {
    public static void main(String[] args) {
        Komik komik = new Komik("Naruto", "Masashi Kishimoto", 200);
        Games game = new Games("Minecraft", "Mojang", 100.5);

        System.out.println("=== Info Komik ===");
        komik.getInfoProduk();

        System.out.println("\n=== Info Games ===");
        game.getInfoProduk();
    }
}