import java.util.Scanner;

public class Employee {
    int id;
    String fname;
    static String lname;
    static String email="avf";

    public Employee(String fname) {
        this.fname = fname;
    }

    public Employee(int id, String fname, String lname) {
        this.id = id;
        this.fname = fname;
        this.lname = lname;
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.println("Enter your first name:");
        String inputName = sc.nextLine();

        Employee e = new Employee(inputName);

        if (e.fname.isEmpty()) {
            e.fname = inputName;
            System.out.println(email);
            System.out.println("First name missing !!");
        } else {
            System.out.println("Name added successfully !!");
        }

        sc.close();
    }
}
