package B2;

public abstract class Asset {
    protected String assetCode;
    protected String name;
    protected double purchasePrice;
    protected int yearUsed;

    public Asset(String assetCode, String name, double purchasePrice, int yearUsed) {
        this.assetCode = assetCode;
        this.name = name;
        this.purchasePrice = purchasePrice;
        this.yearUsed = yearUsed;
    }

    public abstract double getMarketValue();

    public void displayInfo(){
        System.out.println("Ma TS: " + assetCode + " | Ten: " + name + " | Gia mua: " + purchasePrice + " | So nam su dung: " + yearUsed);
    }

    public String getAssetCode() {
        return assetCode;
    }

    public void setAssetCode(String assetCode) {
        this.assetCode = assetCode;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public double getPurchasePrice() {
        return purchasePrice;
    }

    public void setPurchasePrice(double purchasePrice) {
        this.purchasePrice = purchasePrice;
    }

    public int getYearUsed() {
        return yearUsed;
    }

    public void setYearUsed(int yearUsed) {
        this.yearUsed = yearUsed;
    }
}
