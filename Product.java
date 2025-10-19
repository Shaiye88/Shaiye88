// Product.java
public class Product {
    // Attributes
    private String id;
    private String name;
    private double price;
    private double discount;

    // Constructor
    public Product(String id, String name, double price, double discount) {
        this.id = id;
        this.name = name;
        this.price = price;
        this.discount = discount;
    }

    // Getter methods
    public String getId() { return id; }
    public String getName() { return name; }
    public double getPrice() { return price; }
    public double getDiscount() { return discount; }

    // Calculate price after discount
    public double priceAfterDiscount() {
        return price - (price * discount / 100);
    }

    // Calculate final price (after discount + 5% VAT)
    public double finalPrice() {
        double discountedPrice = priceAfterDiscount();
        return discountedPrice + (discountedPrice * 0.05);
    }
}
