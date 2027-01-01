package model;

public class BaggedTea extends TeaProduct {
    private int bagsCount;
    private boolean individualWrapping;

    public BaggedTea(String newId, String newName, String newOriginCountry, double newUnitPrice, int newStockQuantity, int bagsCount, boolean individualWrapping) {
        super(newId, newName, newOriginCountry, newUnitPrice, newStockQuantity);
        this.bagsCount = bagsCount;
        this.individualWrapping = individualWrapping;
    }

    public int getBagsCount() {
        return bagsCount;
    }

    public void setBagsCount(int bagsCount) {
        this.bagsCount = bagsCount;
    }

    public boolean isIndividualWrapping() {
        return individualWrapping;
    }

    public void setIndividualWrapping(boolean individualWrapping) {
        this.individualWrapping = individualWrapping;
    }

    @Override
    public String toString() {
        return super.toString() + '\n' +
                "BaggedTea{" +
                "bagsCount=" + bagsCount +
                ", individualWrapping=" + individualWrapping +
                '}';
    }

    @Override
    public String getDetails() {
        return "Porcovaný čaj, " + getBagsCount() + " sáčků, "
                + (isIndividualWrapping() ? "jednotlivě balené" : "bez jednotlivého balení");
    }
}