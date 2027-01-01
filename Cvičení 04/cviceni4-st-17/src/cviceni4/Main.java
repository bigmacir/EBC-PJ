package cviceni4;

public class Main {
    public static void main(String[] args) {
        Info i = new SkodaOctavia(Palivo.BENZIN, TypMotoru.ČTYŘTAKT, 5);
        printInfo(i);

        Info i2 = new SkodaOctaviaCombi(Palivo.NAFTA, TypMotoru.ČTYŘTAKT, 5);
        System.out.println(i);
        System.out.println(i2);
    }

    public static void printInfo(Info info) {
        System.out.println(info.kdoJsem());
    }
}