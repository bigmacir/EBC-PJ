package geometrie.utvary;

public class Kruh {
    int polomer, stredX, stredY;
    final double pi = 3.1415927;

    int getPolomer() {
        return polomer;
    }

    void setPolomer(int r) {
        polomer = r;
    }

    public int getStredX() {
        return stredX;
    }

    public void setStredX(int stredX) {
        this.stredX = stredX;
    }

    public int getStredY() {
        return stredY;
    }

    public void setStredY(int stredY) {
        this.stredY = stredY;
    }

    public double getPi() {
        return pi;
    }

    double obvod() {
        return 2 * pi * polomer;
    }

    int obvodInt() {
        return (int) obvod();
    }
}
