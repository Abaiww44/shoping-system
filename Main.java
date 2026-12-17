import java.util.Scanner;

public class Main {
    private static Scanner sc = new Scanner(System.in);
    private static Store store = new Store();
    private static Customer customer;
    private static int nextId = 1;

    public static void main(String[] args) {
        customer = new Customer(readText("Ваше имя: "), 1000);
        addDemoProducts();

        boolean running = true;
        while (running) {
            System.out.println();
            customer.printInfo();
            System.out.println("1.Товары 2.Фильтр по цене 3.Добавить товар 4.Удалить товар "
                    + "5.В корзину 6.Корзина 7.Оплатить 8.Очистить корзину 9.Пополнить баланс 0.Выход");
            switch (readText("Выбор: ")) {
                case "1": store.show(); break;
                case "2": store.show(readNumber("Максимальная цена: ", 0, 1000000, false)); break;
                case "3": addProduct(); break;
                case "4": removeProduct(); break;
                case "5": addToCart(); break;
                case "6": customer.showCart(); break;
                case "7": customer.pay(); break;
                case "8": customer.clearCart(); break;
                case "9": customer.addBalance(readNumber("Сумма (1-100000): ", 1, 100000, false)); break;
                case "0": running = false; break;
                default: System.out.println("Нет такого пункта.");
            }
        }
    }

    private static void addDemoProducts() {
        store.add(new Food(nextId++, "Хлеб", 30, 10));
        store.add(new Food(nextId++, "Сыр", 250, 5));
        store.add(new Electronics(nextId++, "Наушники", 400, 3));
        store.add(new Electronics(nextId++, "Телефон", 15000, 2));
    }

    private static void addProduct() {
        if (store.isFull()) {
            System.out.println("Склад переполнен.");
            return;
        }
        int type = (int) readNumber("Тип (1 - еда, 2 - электроника): ", 1, 2, true);
        String name = readText("Название: ");
        double price = readNumber("Цена (0.01-1000000): ", 0.01, 1000000, false);
        int stock = (int) readNumber("Количество (0-1000): ", 0, 1000, true);

        Product p;
        if (type == 1) p = new Food(nextId, name, price, stock);
        else p = new Electronics(nextId, name, price, stock);
        store.add(p);
        System.out.println("Товар добавлен, ID = " + nextId);
        nextId++;
    }

    private static void removeProduct() {
        if (store.remove(readId())) System.out.println("Товар удален.");
        else System.out.println("Товар не найден.");
    }

    private static void addToCart() {
        Product p = store.find(readId());
        if (p == null) System.out.println("Товар не найден.");
        else customer.addToCart(p);
    }

    private static int readId() {
        return (int) readNumber("ID товара: ", 1, 1000000, true);
    }

    private static String readText(String message) {
        System.out.print(message);
        if (!sc.hasNextLine()) System.exit(0);
        return sc.nextLine().trim();
    }

    // Повторяет вопрос, пока не введено правильное число
    private static double readNumber(String message, double min, double max, boolean whole) {
        while (true) {
            String text = readText(message).replace(',', '.');
            try {
                double value = Double.parseDouble(text);
                if (value >= min && value <= max && (!whole || value == (int) value)) {
                    return value;
                }
            } catch (NumberFormatException e) {
                // не число - сообщение ниже
            }
            System.out.println("Неверное значение, повторите.");
        }
    }
}
