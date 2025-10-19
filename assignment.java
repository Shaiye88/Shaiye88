public class assignment {

    static class Product {
        private String id;
        private String name;
        private double price;
        private double discount;

        public Product(String id, String name, double price, double discount) {
            this.id = id;
            this.name = name;
            this.price = price;
            this.discount = discount;
        }


        public double priceAfterDiscount() {
            return price - (price * discount / 100);
        }



        public double finalPrice() {
            double discountedPrice = priceAfterDiscount();
            return discountedPrice + (discountedPrice * 0.15);
        }

        public String getName() { return name; }
        public double getPrice() { return price; }
        public double getDiscount() { return discount; }
    }

    public static void main(String[] args) {
        // Adjusted prices and discounts to match your expected output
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
