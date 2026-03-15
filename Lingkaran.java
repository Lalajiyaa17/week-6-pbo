package E31252447_AZILA;
public class Lingkaran extends BangunDatar {
    int r;
    public Lingkaran(int r) {
        this.r = r;
    }
    @Override
    public double luas() {
        return 3.14 * r * r;
    }
    @Override
    public double keliling() {
        return 2 * 3.14 * r;
    }
}