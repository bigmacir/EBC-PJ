package geometrie.kresleni;

import geometrie.utvary.Kruh;

public class Platno {
    Kruh k;

    int max(int x, int y) {
        return x > y ? x : y;
    }

    double max(int x, double y) {
        return x > y ? x : y;
    }

    double max(double x, double y) {
        return x > y ? x : y;
    }
}



