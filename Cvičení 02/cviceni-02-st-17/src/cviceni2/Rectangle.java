package cviceni2;

public class Rectangle {
    private static int instanceCount = 0;
    private int a, b;

    int getArea() {
        return a * b;
    }

    int getPerimeter() {
        return 2 * (a + b);
    }

    public static int getInstanceCount() {
        return instanceCount;
    }

    private Rectangle(int a, int b) {
        this.a = a;
        this.b = b;
        instanceCount++;
    }
/*
    public Rectangle(int x) {
        this(x, x);
    }

    public Rectangle() {
        this(3, 5);
    }
*/
    static Rectangle getInstance(int a, int b) {
        if (a > 0 && b > 0)
            return new Rectangle(a, b);
        return null;
    }

    static Rectangle getInstance(int x) {
        if (x > 0)
            return new Rectangle(x, x);
        return null;
    }

    static Rectangle getInstance() {
        return new Rectangle(3, 5);
    }

}
