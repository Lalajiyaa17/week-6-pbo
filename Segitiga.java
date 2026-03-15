package E31252447_AZILA;
public class Segitiga extends BangunDatar {
    int alas;
    int tinggi;
    public Segitiga(int alas, int tinggi) {
        this.alas = alas;
        this.tinggi = tinggi;
    }
    @Override
    public double luas() {
        return 0.5 * alas * tinggi;
    }
    @Override
    public double keliling() {
        return alas + tinggi + Math.sqrt((alas*alas) + (tinggi*tinggi));
    }
}