package B2;

public class Computer extends Asset {
    protected String ram;
    protected String cpu;

    public Computer(String assetCode, String name, double purchasePrice, String ram, String cpu, int yearUsed) {
        super(assetCode, name, purchasePrice, yearUsed);
        this.ram = ram;
        this.cpu = cpu;
    }

    @Override
    public double getMarketValue() {
        //Khau hao 20% moi nam
        double depreciatedValue = purchasePrice - (purchasePrice * 0.2 * yearUsed);
        return Math.max(0, depreciatedValue);
    }

    @Override
    public void displayInfo() {
        super.displayInfo();
        System.out.println("RAM: " + ram + " | CPU: " + cpu);
    }
}
