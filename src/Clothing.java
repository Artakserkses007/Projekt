public class Clothing extends Product implements Discountable {
    private String size;

    public Clothing(String name, double price, int id, String size) {
        super(name, price, id);
        this.size = size;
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
        return "Odzież: " + super.toString() + ", Rozmiar: " + size;
    }
}