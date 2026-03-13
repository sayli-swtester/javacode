package module2programs;
//accessing public interface from within the same package
public class ClassB implements InterfaceA {
    @Override
    public void show() {
        System.out.println("Implementing interface method");
    }

    public static void main(String[] args) {

        // Accessing interface variable
        System.out.println(InterfaceA.x);

        // Accessing interface method
        ClassB obj = new ClassB();
        obj.show();
    }
}