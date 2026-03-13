package module2programs;
//accessing methods from within the class
public class Accessspecifiermethods {
public static void add()
{
System.out.println("this is public method");
}
protected static void sub()
{
	System.out.println("this is protected method");
}
private static void mul()
{
	System.out.println("this is private method");
}
 static void div()
{
	 System.out.println("this is default method");
}
	public static void main(String[] args) {
		add();
		sub();
		mul();
		div();
		}
}
