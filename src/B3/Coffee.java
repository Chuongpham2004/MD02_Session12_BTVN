package B3;

public class Coffee extends Drink implements IPromotion {
    public Coffee(String id, String name, double price) {
        super(id, name, price);
    }

    @Override
    public void prepare() {
        System.out.println("Pha bang may");
    }

    @Override
    public void applyDiscount(double percentage) {
        double newPrice = getPrice() - (getPrice() * percentage / 100);
        setPrice(newPrice);
    }
}
