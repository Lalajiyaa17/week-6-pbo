package E31252447_AZILA;
public class Main {
    public static void main(String[] args) {
        Persegi p = new Persegi(4);
        Lingkaran l = new Lingkaran(7);
        Segitiga s = new Segitiga(6,8);
        System.out.println("Persegi");
        System.out.println("Luas: " + p.luas());
        System.out.println("Keliling: " + p.keliling());
        System.out.println("\nLingkaran");
        System.out.println("Luas: " + l.luas());
        System.out.println("Keliling: " + l.keliling());
        System.out.println("\nSegitiga");
        System.out.println("Luas: " + s.luas());
        System.out.println("Keliling: " + s.keliling());
    }
}