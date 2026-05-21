package B2;

public class NetworkDevice extends Asset {
    protected int numberOfPorts;

    public NetworkDevice(String assetCode, String name, double purchasePrice, int numberOfPorts,int yearUsed) {
        super(assetCode, name, purchasePrice,yearUsed);
        this.numberOfPorts = numberOfPorts;
    }

    @Override
    public double getMarketValue() {
        //Khau hao 10% moi nam
        double depreciatedValue = purchasePrice - (purchasePrice * 0.1 * yearUsed);
        return Math.max(0,depreciatedValue);
    }

    @Override
    public void displayInfo() {
        super.displayInfo();
        System.out.println("So cong: " + numberOfPorts);
    }
}
