public class Customer {
    private String name;
    private double balance;
    private int points; // бонусные баллы
    private Product[] cart = new Product[20];
    private int cartCount = 0;

    public Customer(String name, double balance) {
        if (name != null && !name.isEmpty()) this.name = name;
        else this.name = "Гость";
        if (balance > 0) this.balance = balance;
    }

    public String getName() { return name; }
    public double getBalance() { return balance; }
    public int getPoints() { return points; }

    public void addBalance(double amount) {
        if (amount <= 0) {
            System.out.println("Сумма должна быть больше нуля.");
            return;
        }
        balance += amount;
        System.out.printf("Баланс пополнен. Теперь: %.2f%n", balance);
    }

    public void addToCart(Product p) {
        if (cartCount == cart.length) {
            System.out.println("Корзина заполнена.");
            return;
        }
        if (!p.isAvailable()) {
            System.out.println("Товара нет в наличии.");
            return;
        }
        p.setStock(p.getStock() - 1); // товар откладывается со склада
        cart[cartCount] = p;
        cartCount++;
        System.out.println("Добавлено в корзину: " + p.getName());
    }

    public double getTotal() {
        double total = 0;
        for (int i = 0; i < cartCount; i++) {
            total += cart[i].getFinalPrice();
        }
        return total;
    }

    public void showCart() {
        if (cartCount == 0) {
            System.out.println("Корзина пуста.");
            return;
        }
        for (int i = 0; i < cartCount; i++) {
            System.out.printf("%d. %s - %.2f%n", i + 1, cart[i].getName(), cart[i].getFinalPrice());
        }
        System.out.printf("Итого: %.2f%n", getTotal());
    }

    public void clearCart() {
        if (cartCount == 0) {
            System.out.println("Корзина пуста.");
            return;
        }
        for (int i = 0; i < cartCount; i++) {
            cart[i].setStock(cart[i].getStock() + 1); // возвращаем на склад
            cart[i] = null;
        }
        cartCount = 0;
        System.out.println("Корзина очищена.");
    }

    public void pay() {
        if (cartCount == 0) {
            System.out.println("Корзина пуста.");
            return;
        }
        double total = getTotal();
        if (total > balance) {
            System.out.printf("Недостаточно средств: нужно %.2f, на балансе %.2f%n", total, balance);
            return;
        }
        balance -= total;
        int earned = (int) (total / 10); // 1 балл за каждые 10 потраченных
        points += earned;
        for (int i = 0; i < cartCount; i++) {
            cart[i] = null;
        }
        cartCount = 0;
        System.out.printf("Оплачено %.2f. Начислено баллов: %d. Баланс: %.2f%n", total, earned, balance);
    }

    public void printInfo() {
        System.out.printf("Покупатель: %s | баланс %.2f | баллы %d | в корзине %d%n",
                name, balance, points, cartCount);
    }
}
