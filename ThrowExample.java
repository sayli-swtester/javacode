package module2programs;

public class ThrowExample {

    static int age =17;

    public static void main(String[] args) {
    	try {
    	   if (age < 18) {
              
               throw new ArithmeticException("Not eligible to vote");
               
           }
           else {
               System.out.println("Eligible to vote");
           }
      
        }
        catch (ArithmeticException e) {
            System.out.println("Exception caught: " + e.getMessage());
            System.out.println("Enter age greater than 18");
        }
    }
}
