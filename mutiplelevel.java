package module2programs;
//Assignment 38 - multiple level inheritance 
interface I1
{
	void hello();
}

interface I2
{
	void hi();
}
public class mutiplelevel implements I1,I2{

	public static void main(String[] args) {
		mutiplelevel obj = new mutiplelevel();
		obj.hello();
        obj.hi();
	}

	@Override
	public void hi() {
	System.out.println("hi from first interface");
	}

	@Override
	public void hello() {
		System.out.println("hello from second interface");
		}

}
