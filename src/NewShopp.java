import java.util.*;

public class NewShopp {
    public static Map<User, Product> map = new HashMap<User, Product>();
    public static Queue<Order> orderQueue = new LinkedList<>();
    public static List<Order> orderList = new LinkedList<>();
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
         // for user and product data
        Queue<Order> ord = new LinkedList<Order>(); // for Order list
        int number = 1;
        while(true) {
            try {
                try {
                    System.out.println("\n\n Main Menu \n" +
                            "1. Add new User and its Product details \n" +
                            "2. Get Product Details \n" +
                            "3. Update the Quantity of the product \n" +
                            "4. Delete any Product of specific user \n" +
                            "5. Delete the User \n" +
                            "6. Place an Order \n" +
                            "7. Show All Orders");
                    number = Integer.parseInt(sc.nextLine());
                } catch (NumberFormatException e) {
                    System.out.println("Please enter a valid number");
                }
                switch (number) {
                    case 1:
                        try {
                            System.out.println("Enter User name: ");
                            String uname = sc.nextLine();
                            String regex1 = "^[A-Za-z ]{1,25}$";
                            if (uname.matches(regex1)) {
                                // Check if username already exists (by comparing name field in User objects)
                                boolean userExists = false;
                                for (User u : map.keySet()) {
                                    if (u.getName().equalsIgnoreCase(uname)) {
                                        userExists = true;
                                        break;
                                    }
                                }
                                if (userExists) {
                                    System.out.println("Username already exists!");
                                    break;
                                }

                                // Email input and validation
                                System.out.println("Enter Email: ");
                                String email = sc.nextLine();
                                String regex2 = "^[a-zA-Z0-9._%+-]+@[a-zA-Z0-9.-]+\\.[a-zA-Z]{2,}$";
                                if (!email.matches(regex2)) {
                                    System.out.println("Invalid Email!");
                                    break;
                                }

                                // Contact input and validation
                                System.out.println("Enter contact number: ");
                                String contact = sc.nextLine();
                                String regex3 = "^[0-9]{10}$";
                                if (!contact.matches(regex3)) {
                                    System.out.println("Invalid Contact Number!");
                                    break;
                                }

                                // Product name input and validation
                                System.out.println("Enter product name: ");
                                String pname = sc.nextLine();
                                String regex4 = "^[a-zA-Z]{1,25}$";
                                if (!pname.matches(regex4)) {
                                    System.out.println("Invalid Product Name!");
                                    break;
                                }

                                // Product quantity input
                                System.out.println("Enter product quantity: ");
                                int quantity = 0;
                                try {
                                    quantity = Integer.parseInt(sc.nextLine());
                                } catch (NumberFormatException e) {
                                    System.out.println("Quantity must be an integer!");
                                }

                                // All inputs are valid; insert into map
                                User user = new User(uname, email, contact);
                                Product product = new Product(pname, quantity);
                                map.put(user, product);
                                System.out.println("User and product added successfully!");

                                for (Map.Entry<User, Product> entry : map.entrySet()) {
                                    System.out.println("Name: " + entry.getKey().getName());
                                    System.out.println("Email: " + entry.getKey().getEmail());
                                    System.out.println("Contact: " + entry.getKey().getContact());
                                    System.out.println("Product: " + entry.getValue().getPname());
                                    System.out.println("Quantity: " + entry.getValue().getQuantity());
                                }

                            } else {
                                System.out.println("Invalid User Name!");
                            }
                        } catch (NumberFormatException e) {
                            System.out.println("Quantity must be a number!");
                        } catch (Exception e) {
                            System.out.println("Something went wrong: " + e.getMessage());
                        }
                        break;
                    case 2:
                        System.out.println("Enter username or email or contact number: ");
                        String data = sc.nextLine();
                        boolean userExists = false;
                        User muser = null;
                        for (User u : map.keySet()) {
                            if (u.getName().equalsIgnoreCase(data) || u.getEmail().equalsIgnoreCase(data) || u.getContact().equalsIgnoreCase(data)) {
                                userExists = true;
                                muser = u;
                                break;
                            } else {
                                System.out.println("Invalid Input !");
                            }
                        }
                        Product p = map.get(muser);
                        System.out.println("User Details-");
                        System.out.println("User name: " + muser.getName());
                        System.out.println("Email: " + muser.getEmail());
                        System.out.println("Contact number: " + muser.getContact());
                        System.out.println("Product Details-");
                        System.out.println("Product name: " + p.getPname());
                        System.out.println("Product Quantity" + p.getQuantity());
                        break;
                    case 3:
                        System.out.println("Enter username or email or contact number: ");
                        String check = sc.nextLine();
                        User us = null;
                        boolean checkExists = false;
                        for (User u : map.keySet()) {
                            if (u.getName().equalsIgnoreCase(check) || u.getEmail().equalsIgnoreCase(check) || u.getContact().equalsIgnoreCase(check)) {
                                checkExists = true;
                                us = u;
                                break;
                            }
                        }
                        Product pro = map.get(us);
                        System.out.println("Current product quantity: " + pro.getQuantity());
                        System.out.println("Enter updated quantity: ");
                        try {
                            int updatedQuantity = Integer.parseInt(sc.nextLine());
                            pro.setQuantity(updatedQuantity);
                            System.out.println("Product Details Updated-");
                            System.out.println("Product name: " + pro.getPname());
                            System.out.println("Product Quantity" + pro.getQuantity());
                        } catch (NumberFormatException e) {
                            System.out.println("Quantity must be an integer!");
                        }
                        break;
                    case 4:
                        System.out.println("Enter username or email or contact number: ");
                        String check2 = sc.nextLine();
                        boolean found = false;

                        for (Map.Entry<User, Product> entry : map.entrySet()) {
                            User user = entry.getKey();

                            if (user.getName().equalsIgnoreCase(check2) ||
                                    user.getEmail().equalsIgnoreCase(check2) ||
                                    user.getContact().equalsIgnoreCase(check2)) {

                                entry.getValue().setQuantity(0);
                                System.out.println("Product quantity set to 0 for user: " + user.getName());
                                found = true;
                                break;
                            }
                        }

                        if (!found) {
                            System.out.println("User not found!");
                        }
                        break;
                    case 5:
                        System.out.println("Enter username or email or contact number: ");
                        String check3 = sc.nextLine();
                        for (User use : map.keySet()) {
                            if (use.getName().equalsIgnoreCase(check3) || use.getEmail().equalsIgnoreCase(check3) || use.getContact().equalsIgnoreCase(check3)) {
                                map.remove(use);
                            } else {
                                System.out.println("User not found!");
                            }
                        }
                        break;
                    case 6:
                        System.out.println("Enter customer name: ");
                        String cname = sc.nextLine();

                        boolean userFound = false;
                        User matchedUser = null;

                        try {
                            for (User u : map.keySet()) {
                                if (u.getName().equalsIgnoreCase(cname)) {
                                    userFound = true;
                                    matchedUser = u;
                                    break;
                                }
                            }

                            String prodname = "";
                            int newQuantity = 0;

                            if (userFound && matchedUser != null) {
                                Product product = map.get(matchedUser);
                                int quantity1 = 0;

                                System.out.println("Enter product name: ");
                                prodname = sc.nextLine();

                                if (product.getPname().equalsIgnoreCase(prodname)) {
                                    System.out.println("Enter quantity to add: ");
                                    int quantity = Integer.parseInt(sc.nextLine());

                                    newQuantity = product.getQuantity() + quantity;
                                    product.setQuantity(newQuantity);

                                    System.out.println("Quantity updated successfully! New quantity: " + newQuantity);
                                } else {
                                    System.out.println("Enter quantity: ");
                                    quantity1 = Integer.parseInt(sc.nextLine());
                                    product.setPname(prodname);
                                    product.setQuantity(quantity1);

                                    newQuantity = quantity1;

                                    System.out.println("Product and Quantity updated successfully! New Product: " + prodname + ", New quantity: " + quantity1);
                                }

                                // Create order only if user found and product updated
                                Order order = new Order(cname, prodname, quantity1);
                                orderQueue.add(order);
                                orderList.add(order);
                                System.out.println("Order added successfully!");
                            } else {
                                System.out.println("User not found !");
                            }
                        } catch (NumberFormatException e) {
                            System.out.println("Quantity must be an integer!");
                        }
                        break;

                    case 7:
                        System.out.println("Order Details-");
                        System.out.println(orderList);
                        break;

                    default:
                        System.out.println("Enter valid option!");
                }
            }catch(Exception e){
                System.out.println("An unexpected error occured" + e.getMessage());
            }
        }
    }
}