public class Electronics extends Product implements Discountable {
    private String brand;

    public Electronics(String name, double price, int id, String brand) {
        super(name, price, id);
        this.brand = brand;
    }

    @Override
    public void applyDiscount(double percent) {
        if (percent > 100){
            System.out.println("Chcesz zniżkę wynoszącą 100%");
            percent=0;
        }
        this.price = this.price * ((100 - percent) / 100);
    }

    @Override
    public String toString() {
        return "Elektronika: " + super.toString() + ", Marka: " + brand;
    }
}