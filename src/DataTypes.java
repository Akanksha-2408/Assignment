public class DataTypes {
    public static void main(String[] args) {
        byte age = 25;  //1 byte
        short year = 2025; //2 bytes
        int salary = 50000; //4 bytes;
        long distance = 123456789L; //8 bytes

        float pi = 3.14f; //4 bytes -single precision  -approx 7 digit precision
        double e = 2.718281828; //8 bytes -Double precision  -approx 15 digit precision

        char grade = 'A'; //1 byte
        boolean flag = true; //1 bit

        System.out.println("Age: " + age);
        System.out.println("Year: " + year);
        System.out.println("Salary: " + salary);
        System.out.println("Distance: " + distance);
        System.out.println("Pi: " + pi);
        System.out.println("E: " + e);
        System.out.println("Grade: " + grade);
        System.out.println("Is Java fun? " + flag);

        //Type Casting
        // Implicit
        float sal = 100000.56f;
        double hr = sal;
        System.out.println("float sal: " + sal);
        System.out.println("double hr: " + hr);

        //Explicit
        double dob = 1.456d;
//        float flo = (double)dob;  // Not possible
        System.out.println("double dob: " + sal);
        System.out.println("float flo: " + hr);
    }
}
