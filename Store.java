public class Store {
    private Product[] products = new Product[50];
    private int count = 0;

    public boolean isFull() {
        return count == products.length;
    }

    public boolean add(Product p) {
        if (p == null || isFull()) return false;
        products[count] = p;
        count++;
        return true;
    }

    private int findIndex(int id) {
        for (int i = 0; i < count; i++) {
            if (products[i].getId() == id) return i;
        }
        return -1;
    }

    public Product find(int id) {
        int i = findIndex(id);
        if (i == -1) return null;
        return products[i];
    }

    public boolean remove(int id) {
        int index = findIndex(id);
        if (index == -1) return false;
        for (int i = index; i < count - 1; i++) {
            products[i] = products[i + 1];
        }
        count--;
        products[count] = null;
        return true;
    }

    // Перегрузка: все товары
    public void show() {
        show(Double.MAX_VALUE);
    }

    // Перегрузка: только товары не дороже maxPrice
    public void show(double maxPrice) {
        int shown = 0;
        for (int i = 0; i < count; i++) {
            if (products[i].getFinalPrice() <= maxPrice) {
                products[i].printInfo();
                shown++;
            }
        }
        System.out.println("Показано: " + shown + " из " + count);
    }
}
