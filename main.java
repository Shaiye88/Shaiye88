public class main {
    public static void main(String[] args) {
        Product product1 = new Product("P101", "Laptop", 500.0, 10);
        Product product2 = new Product("P102", "Phone", 300.0, 5);

        System.out.println("Detailed Calculation:");
        System.out.println(product1.getName() + " original: " + product1.getPrice() +
                ", after discount: " + product1.priceAfterDiscount() +
                ", final with VAT: " + product1.finalPrice());

        System.out.println(product2.getName() + " original: " + product2.getPrice() +
                ", after discount: " + product2.priceAfterDiscount() +
                ", final with VAT: " + product2.finalPrice());
    }
}
