public class Book extends Product implements Discountable {
    private String author;

    public Book(String name, double price, int id, String author) {
        super(name, price, id);
        this.author = author;
    }

    @Override
    public void applyDiscount(double percent) {
        if (percent > 100){
            System.out.println("Chcesz zniżkę wynoszącą 100%");
            percent=0;
        }
        this.price = Math.round((this.price * ((100 - percent) / 100)) * Math.pow(10, 2)) / Math.pow(10, 2);
    }

    @Override
    public String toString() {
        return "Książka: " + super.toString() + ", Autor: " + author;
    }
}