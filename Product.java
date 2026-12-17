public abstract class Product {
    private int id;
    private String name;
    private double price;
    private int stock; // сколько штук на складе

    public Product(int id, String name, double price, int stock) {
        this.id = id;
        if (name != null && !name.isEmpty()) this.name = name;
        else this.name = "Без названия";
        setPrice(price);
        setStock(stock);
    }

    public int getId() { return id; }
    public String getName() { return name; }
    public double getPrice() { return price; }
    public int getStock() { return stock; }

    public void setPrice(double price) {
        if (price > 0) this.price = price;
    }

    public void setStock(int stock) {
        if (stock >= 0) this.stock = stock;
    }

    // Каждый тип товара задает свое название типа и свою скидку
    public abstract String getType();
    public abstract double getDiscount();

    public double getFinalPrice() {
        return price * (1 - getDiscount());
    }

    public boolean isAvailable() {
        return stock > 0;
    }

    public void printInfo() {
        String status = isAvailable() ? "в наличии: " + stock : "нет в наличии";
        System.out.printf("ID %d | %s | %s | цена %.2f, со скидкой %.2f | %s%n",
                id, getType(), name, price, getFinalPrice(), status);
    }
}
