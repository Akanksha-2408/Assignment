import java.util.Scanner;

public class UserClass extends DataTypes{
    long prn;
    public static void  main(String args[]){
        DataTypes d = new UserClass();
        if(d instanceof UserClass) {
            System.out.println("True !!");
        }
    }
}
