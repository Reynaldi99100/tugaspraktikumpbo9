public class MainKucing {
    public static void main(String[] args) {
        Kucing kucing = new Kucing("Mimi");
        kucing.makan(); // dari superclass
        System.out.println(kucing.display()); // dari subclass
    }
}