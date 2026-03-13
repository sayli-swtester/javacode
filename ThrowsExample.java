package module2programs;
public class ThrowsExample {

    public static void main(String[] args) throws Exception {

        int marks = 110;

        try {
            if (marks < 0 || marks > 100) {
                 
                throw new Exception("Invalid marks entered");
            }
            System.out.println("Marks entered: " + marks);
        }
        catch (Exception e) {
            System.out.println("Exception handled: " + e.getMessage());
        }
    }
}
