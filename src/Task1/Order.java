package Task1;

public class Order {
    private String customerName;
    private String productName;
    private int quantity;

    public Order(String customerName, String productName, int quantity) {
        this.customerName = customerName;
        this.productName = productName;
        this.quantity = quantity;
    }

    @Override
    public String toString() {
        return "Customer: " + customerName + ", Product: " + productName + ", Quantity: " + quantity;
    }
}

