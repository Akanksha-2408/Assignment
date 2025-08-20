// Id Auto-generation

import java.util.*;

public class newUser {

    static int id = 1;
    String name;
    static Map<Integer, String> map = new HashMap<>();

//    public newUser() {
//        this.id++;
//    }

    public newUser(String name) {
        this.id++;
        this.name = name;
    }

    public static void printData() {
        for(Map.Entry<Integer, String> entry : map.entrySet()) {
            System.out.println(entry.getKey() + ": " + entry.getValue());
        }
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        boolean flag = true;
        while(flag) {
            System.out.println("1.Add User\n" +
                    "2.Remove User\n" +
                    "3.User data\n" +
                    "4.Exit\n");
            try {
                int choice = sc.nextInt();
                sc.nextLine();
                switch (choice) {
                    case 1:
                        System.out.println("Enter username: ");
                        String name = sc.nextLine();
                        String regex1 = "^[a-zA-Z]+(?:[\\s-'][a-zA-Z]+)*$";
                        if (name.matches(regex1)) {
                            if (!map.containsKey(name)) {
                                map.put(id++, name);
                            } else {
                                System.out.println("User already exists !");
                            }
                        } else {
                            System.out.println("Invalid user name !");
                        }
                        break;

                    case 2:
                        System.out.println("Enter user name and Id to remove: ");
                        //1String uname = sc.nextLine();
                        int uid = Integer.parseInt(sc.nextLine());
                        if (map.containsKey(uid)) {
                            map.remove(uid);
                        } else {
                            System.out.println("User name does not exist!");
                        }
                        break;
                    case 3:
                        printData();
                        break;
                    case 4:
                        flag = false;
                        System.exit(0);
                    default:
                        System.out.println("Invalid choice !");
                        break;
                }
            }
            catch(NumberFormatException e) {
                System.out.println("Invalid choice !");

            }
            catch(Exception e) {
                System.out.println("Enter valid Input !!");
                break;
            }
        }
    }
}
