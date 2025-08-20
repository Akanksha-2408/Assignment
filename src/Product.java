public class Product {
    private String pname;
    private int quantity;

    public Product(String pname, int quantity) {
        this.pname = pname;
        this.quantity = quantity;
    }

    public String getPname() { return pname; }
    public void setPname(String pname) { this.pname = pname; }
    public int getQuantity() { return quantity; }
    public void setQuantity(int quantity) { this.quantity = quantity; }

    @Override
    public String toString() {
        return "Product: " + pname + ", Quantity: " + quantity;
    }
}
