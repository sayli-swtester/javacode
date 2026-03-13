
//Assignment 36 - WAP using abstract method and abstract class
package module2programs;

abstract class S1 { 
    abstract void display(); 
} 

class S2 extends S1 { 
    void display() { 
        System.out.println("This is an abstract method's implementation"); 
    }
}

public class AbstractS1 {
    public static void main(String[] args) { 
        S2 obj = new S2(); 
        obj.display(); 
    }
}
