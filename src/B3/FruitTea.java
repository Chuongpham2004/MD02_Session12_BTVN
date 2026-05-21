package B3;

public class FruitTea extends Drink implements IPromotion {

    public FruitTea(String id, String name, double price) {
        super(id, name, price);
    }

    @Override
    public void prepare() {
        System.out.println("Lac voi da va trai cay tuoi");
    }

    @Override
    public void applyDiscount(double percentage) {
        double newPrice = getPrice() - (getPrice() * percentage / 100);
        setPrice(newPrice);
    }
}
