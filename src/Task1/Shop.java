package Task1;

import java.util.*;

public class Shop {

    public static Map<User, Set<Product>> map = new HashMap<>();
    public static Queue<Order> queue = new LinkedList<Order>();
    public static List<Order> list = new LinkedList<>();

    static Scanner sc = new Scanner(System.in);

    public static void main(String[] args) {

        while (true) {
            try {
                int ch = Choice();
                switch (ch) {
                    case 1:
                        AddUser();
                        break;
                    case 2:
                        GetDetails();
                        break;
                    case 3:
                        UpdateQuantity();
                        break;
                    case 4:
                        removeProduct();
                        break;
                    case 5:
                        deleteUser();
                        break;
                    case 6:
                        PlaceOrder();
                        break;
                    case 7:
                        OrderDetails();
                        break;
                    case 8:
                        System.exit(0);
                    default:
                        System.out.println("Wrong choice");
                }
            } catch (Exception e) {
                System.out.println(e.getMessage());
            }
        }
    }


    public static int Choice() {
        int number = 0;
        try {
            System.out.println("\n\n Main Menu \n" +
                    "1. Add new User and its Product details \n" +
                    "2. Get Product Details \n" +
                    "3. Update the Quantity of the product \n" +
                    "4. Delete any Product of specific user \n" +
                    "5. Delete the user \n" +
                    "6. Place an order \n" +
                    "7. Show all orders\n" +
                    "8. Exit");
            System.out.println("Enter your choice: ");
            number = Integer.parseInt(sc.nextLine());
        } catch (NumberFormatException e) {
            System.out.println("Enter valid number !");
        }
        return number;
    }

    public static void AddUser() {
        System.out.println("Enter User name: ");
        String uname = sc.nextLine();

        if (!Regex.NameValidation(uname)) {
            System.out.println("Invalid Username !");
            return;
        }

        // Check if username already exists
        for (User u : map.keySet()) {
            if (u.getName().equalsIgnoreCase(uname)) {
                System.out.println("Username already exists!");
                return;
            }
        }

        System.out.println("Enter Email: ");
        String email = sc.nextLine();
        if (!Regex.EmailValidation(email)) {
            System.out.println("Invalid Email!");
            return;
        }

        // Check if email already exists
        for (User u : map.keySet()) {
            if (u.getEmail().equalsIgnoreCase(email)) {
                System.out.println("Email already exists!");
                return;
            }
        }

        System.out.println("Enter contact number: ");
        String contact = sc.nextLine();
        if (!Regex.ContactValidation(contact)) {
            System.out.println("Invalid contact number!");
            return;
        }

        for (User u : map.keySet()) {
            if (u.getContact().equals(contact)) {
                System.out.println("Contact number already exists!");
                return;
            }
        }

        User user = new User(uname, email, contact);
        Set<Product> productSet = new HashSet<>();

        // Add multiple products
        while (true) {
            System.out.println("Enter product name (or type 'exit' to finish): ");
            String pname = sc.nextLine();

            if (pname.equalsIgnoreCase("exit")) {
                break;
            }

            if (!Regex.ProductNameValidation(pname)) {
                System.out.println("Invalid product name!");
                continue;
            }

            System.out.println("Enter product quantity: ");
            int qty;
            try {
                qty = Integer.parseInt(sc.nextLine());
            } catch (NumberFormatException e) {
                System.out.println("Quantity must be a number!");
                continue;
            }

            Product product = new Product(pname, qty);
            if (!productSet.add(product)) {
                System.out.println("Product already exists and won't be added again.");
            }
        }

        map.put(user, productSet);
        System.out.println("User and products added successfully.");
    }


    public static void removeProduct() {
        System.out.println("Enter username: ");
        String uname = sc.nextLine();

        for (User user : map.keySet()) {
            if (user.getName().equalsIgnoreCase(uname)) {
                System.out.println("Enter product name to remove: ");
                String pname = sc.nextLine();

                Set<Product> products = map.get(user);
                Iterator<Product> iterator = products.iterator();

                while (iterator.hasNext()) {
                    Product p = iterator.next();
                    if (p.getPname().equalsIgnoreCase(pname)) {
                        iterator.remove();
                        System.out.println("Product Removed Successfully!");
                        return;
                    }
                }

                System.out.println("Product not found.");
                return;
            }
        }

        System.out.println("User not found!");
    }


    public static void UpdateQuantity() {
        System.out.println("Enter username: ");
        String uname = sc.nextLine();

        for (User user : map.keySet()) {
            if (user.getName().equalsIgnoreCase(uname)) {
                System.out.println("Enter product name: ");
                String pname = sc.nextLine();

                Set<Product> products = map.get(user);
                for (Product product : products) {
                    if (product.getPname().equalsIgnoreCase(pname)) {
                        System.out.println("Enter new quantity: ");
                        int qty;
                        try {
                            qty = Integer.parseInt(sc.nextLine());
                        } catch (NumberFormatException e) {
                            System.out.println("Quantity must be a number!");
                            return;
                        }

                        product.setQuantity(qty);
                        System.out.println("Quantity updated successfully!");
                        return;
                    }
                }

                System.out.println("Product not found!");
                return;
            }
        }

        System.out.println("User not found!");
    }


    public static void GetDetails() {
        for (Map.Entry<User, Set<Product>> entry : map.entrySet()) {
            User user = entry.getKey();
            System.out.println("Name: " + user.getName());
            System.out.println("Email: " + user.getEmail());
            System.out.println("Contact: " + user.getContact());

            Set<Product> products = entry.getValue();
            for (Product p : products) {
                System.out.println("Product: " + p.getPname());
                System.out.println("Quantity: " + p.getQuantity());
            }
        }
    }


    public static void deleteUser() {
        System.out.println("Enter username: ");
        String uname = sc.nextLine();
        for (User u : map.keySet()) {
            if (u.getName().equalsIgnoreCase(uname)) {
                map.remove(u);
                System.out.println("User deleted successfully!");
            } else {
                System.out.println("User not found!");
            }
        }
    }


    public static void PlaceOrder() {
        System.out.println("Enter customer name: ");
        String cname = sc.nextLine();

        User matchedUser = null;

        for (User user : map.keySet()) {
            if (user.getName().equalsIgnoreCase(cname)) {
                matchedUser = user;
                break;
            }
        }

        String pname = "";
        int quantity = 0;

        if (matchedUser == null) {
            System.out.println("User not found. Please register first.");
            AddUser();

            for (User user : map.keySet()) {
                if (user.getName().equalsIgnoreCase(cname)) {
                    matchedUser = user;
                    break;
                }
            }

            if (matchedUser == null) {
                System.out.println("Registration failed. Order not placed.");
                return;
            }

            Set<Product> products = map.get(matchedUser);
            Product lastProduct = null;

            for (Product p : products) {
                lastProduct = p;
            }

            if (lastProduct != null) {
                Order order = new Order(cname, lastProduct.getPname(), lastProduct.getQuantity());
                queue.add(order);
                list.add(order);
                System.out.println("Order added successfully!");
            } else {
                System.out.println("No product found for the user. Order not placed.");
            }

            return;
        }

        System.out.println("Enter product name: ");
        pname = sc.nextLine();

        System.out.println("Enter quantity: ");
        try {
            quantity = Integer.parseInt(sc.nextLine());
        } catch (NumberFormatException e) {
            System.out.println("Quantity must be an integer!");
            return;
        }

        Set<Product> products = map.get(matchedUser);
        Product targetProduct = null;

        for (Product product : products) {
            if (product.getPname().equalsIgnoreCase(pname)) {
                targetProduct = product;
                break;
            }
        }

        if (targetProduct != null) {
            // Product exists, update quantity
            int newQuantity = targetProduct.getQuantity() + quantity;
            targetProduct.setQuantity(newQuantity);
            System.out.println("Product exists. Quantity updated to: " + newQuantity);
        } else {
            Product newProduct = new Product(pname, quantity);
            products.add(newProduct);
            System.out.println("New product added with quantity: " + quantity);
        }

        Order order = new Order(cname, pname, quantity);
        queue.add(order);
        list.add(order);
        System.out.println("Order added successfully!");
    }

    public static void OrderDetails() {
        System.out.println("Order Details-");
        for (Order order : list) {
            System.out.println(order);
        }
    }

}
