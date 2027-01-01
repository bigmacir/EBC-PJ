package cviceni2;

public class Backpack {
    private final int volume, loadCapacity;
    private int remainingVolume, remainingLoadCapacity;

    public Backpack(int volume, int loadCapacity) {
        this.volume = remainingVolume = volume;
        this.loadCapacity = remainingLoadCapacity = loadCapacity;
    }

    public boolean putItem(Item item) {
        if (item.getVolume() <= remainingVolume
                && item.getWeight() <= remainingLoadCapacity) {
            remainingVolume -= item.getVolume();
            remainingLoadCapacity -= item.getWeight();
            return true;
        } else return false;
    }

    public int getVolume() {
        return volume;
    }

    public int getLoadCapacity() {
        return loadCapacity;
    }

    public int getRemainingVolume() {
        return remainingVolume;
    }

    public int getRemainingLoadCapacity() {
        return remainingLoadCapacity;
    }
}
