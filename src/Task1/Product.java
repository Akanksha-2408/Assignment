package Task1;

import java.util.Objects;

public class Product {
    private String pname;
    private int quantity;

    public Product(String pname, int quantity) {
        this.pname = pname;
        this.quantity = quantity;
    }

    public String getPname() {
        return pname;
    }

    public void setPname(String pname) {
        this.pname = pname;
    }

    public int getQuantity() {
        return quantity;
    }

    public void setQuantity(int quantity) {
        this.quantity = quantity;
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (!(o instanceof Product)) return false;
        Product product = (Product) o;
        return pname.equalsIgnoreCase(product.pname); // ignore case for name comparison
    }

    @Override
    public int hashCode() {
        return Objects.hash(pname.toLowerCase()); // normalize case
    }

    @Override
    public String toString() {
        return "Product{" +
                "name='" + pname + '\'' +
                ", quantity=" + quantity +
                '}';
    }
}
