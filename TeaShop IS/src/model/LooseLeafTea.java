package model;

public class LooseLeafTea extends TeaProduct {
    private int packageWeightGrams;
    private int recommendedTemp;

    public LooseLeafTea (String newId, String newName, String newOriginCountry,
                        double newUnitPrice, int newStockQuantity, int newPackageWeightGrams,
                        int newRecommendedTemp) {
        super(newId, newName, newOriginCountry, newUnitPrice, newStockQuantity);
        this.packageWeightGrams = newPackageWeightGrams;
        this.recommendedTemp = newRecommendedTemp;
    }

    public int getPackageWeightGrams() {
        return packageWeightGrams;
    }

    public void setPackageWeightGrams(int newPackageWeightGrams) {
        this.packageWeightGrams = newPackageWeightGrams;
    }

    public int getRecommendedTemp() {
        return recommendedTemp;
    }

    public void setRecommendedTemp(int newRecommendedTemp) {
        this.recommendedTemp = newRecommendedTemp;
    }

    @Override
    public String toString() {
        return super.toString() + '\n' +
                "LooseLeafTea{" +
                "packageWeightGrams=" + packageWeightGrams +
                ", recommendedTemp=" + recommendedTemp +
                '}';
    }

    @Override
    public String getDetails() {
        return "Sypaný čaj, " + getPackageWeightGrams() + " g, doporučená teplota "
                + getRecommendedTemp() + " °C";
    }
}
