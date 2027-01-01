package Model;

import java.util.Objects;

public abstract class TeaProduct {
    private String id;
    private String name;
    private String originCountry;
    private double unitPrice;
    private int stockQuantity;

    public TeaProduct(String newId, String newName, String newOriginCountry,
                      double newUnitPrice, int newStockQuantity) {
        this.id = newId;
        this.name = newName;
        this.originCountry = newOriginCountry;
        this.unitPrice = newUnitPrice; // price for 100g
        this.stockQuantity = newStockQuantity;
    }

    public String getId() {
        return id;
    }

    public void setId(String newId) {
        this.id = newId;
    }

    public String getName() {
        return name;
    }

    public void setName(String newName) {
        this.name = newName;
    }

    public String getOriginCountry() {
        return originCountry;
    }

    public void setOriginCountry(String newOriginCountry) {
        this.originCountry = newOriginCountry;
    }

    public double getUnitPrice() {
        return unitPrice;
    }

    public void setUnitPrice(double newUnitPrice) {
        this.unitPrice = newUnitPrice;
    }

    public int getStockQuantity() {
        return stockQuantity;
    }

    public void setStockQuantity(int newStockQuantity) {
        this.stockQuantity = newStockQuantity;
    }

    @Override
    public int hashCode() {
        return Objects.hash(id);
    }

    @Override
    public boolean equals(Object obj) {
        if (this == obj) return true;
        if (!(obj instanceof TeaProduct teaproduct)) return false;
        return Objects.equals(id, teaproduct.id);
    }

    @Override
    public String toString() {
        return "TeaProduct{" +
                "id='" + id + '\'' +
                ", name='" + name + '\'' +
                ", originCountry='" + originCountry + '\'' +
                ", unitPrice=" + unitPrice +
                ", stockQuantity=" + stockQuantity +
                '}';
    }
}
