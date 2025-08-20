public class CustomException {
    public static void Check(Integer id) throws MyCustomException {
        if(id == null){
            throw new MyCustomException("Invalid ID !");
        }
        else {
            System.out.println("Custom Exception did not occur !");
        }
    }
    public static void main(String[] args) {
        try {
            Check(0);
        }catch(MyCustomException ce) {
            ce.getMessage();
        }
    }
}
