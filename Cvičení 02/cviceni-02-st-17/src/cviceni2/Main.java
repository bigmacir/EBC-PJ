package cviceni2;

public class Main {
    public static void main(String[] args) {
        Backpack backpack = new Backpack(10, 10);
        Item item1 = new Item(5, 4);
        Item item2 = new Item(5, 5);
        Item item3 = new Item(1, 1);
        System.out.println(backpack.putItem(item1));
        System.out.println(backpack.putItem(item2));
        System.out.println(backpack.putItem(item3));

        System.out.println(Rectangle.getInstanceCount());
        Rectangle r1 = Rectangle.getInstance(10, 15);
        System.out.println("Obsah: " + r1.getArea());
        System.out.println("Obvod: " + r1.getPerimeter());
        System.out.println(Rectangle.getInstanceCount());
        Rectangle.getInstance();
        System.out.println(Rectangle.getInstanceCount());
        Rectangle.getInstance(-3);
        System.out.println(Rectangle.getInstanceCount());
    }
}