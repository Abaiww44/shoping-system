public class Food extends Product {

    public Food(int id, String name, double price, int stock) {
        super(id, name, price, stock);
    }

    @Override
    public String getType() { return "Еда"; }

    @Override
    public double getDiscount() { return 0.05; }
}
