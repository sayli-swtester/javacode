package module2programs;

public class FinallyExample {

    public static void main(String[] args) {

        try {
            int a = 10;
            int b = 0;
            int c = a / b;  
            System.out.println(c);
        }
        catch (ArithmeticException e) {
            System.out.println("Exception handled: Division by zero");
        }
        finally {
       System.out.println("Finally block executed here");
        }
    }
}