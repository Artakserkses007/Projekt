import java.util.ArrayList;

public class Main {
    public static void main(String[] args) {
        ArrayList<Product> cart = new ArrayList<>();
        Book book = new Book("Wiedźmin", 49.99, 1, "Andrzej Sapkowski");
        Electronics phone = new Electronics("Smartfon", 1999.00, 2, "Samsung");
        Clothing tshirt = new Clothing("Koszulka", 79.90, 3, "L");

        cart.add(book);
        cart.add(phone);
        cart.add(tshirt);

        book.applyDiscount(35);
        phone.applyDiscount(30);
        tshirt.applyDiscount(25);

        System.out.println("Twój koszyk po zniżkach");
        double total = 0;
        for (Product p : cart) {
            System.out.println(p);
            total += p.getPrice();
        }

        System.out.println("");
        System.out.printf("Łączna kwota: %.2f zł%n", total);
    }
}