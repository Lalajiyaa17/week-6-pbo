package E31252447_AZILA;
public class Persegi extends BangunDatar {
    int sisi;
    public Persegi(int sisi) {
        this.sisi = sisi;
    }
    @Override
    public double luas() {
        return sisi * sisi;
    }
    @Override
    public double keliling() {
        return 4 * sisi;
    }
}