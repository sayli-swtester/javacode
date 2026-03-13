package module2programs;
abstract class C1
{	abstract void m1();  
	void m2() {
		System.out.println("m2 method from C1");  // achieving 50 percent abstraction here
	}
}
abstract class C2 extends C1
{
	abstract void m3();    // achieving 100 percent abstraction here
	abstract void m4();
}
public class percentabstraction extends C2 {
	public static void main(String[] args) {
		percentabstraction ob1 = new percentabstraction();
		ob1.m1();
		ob1.m2();
		ob1.m3();
		ob1.m4();
	}
		void m3() {
		System.out.println("m3 method from C2");
	}
		void m4() {
		System.out.println("m4 method from C2");
		}
		void m1() {
		System.out.println("m1 method from C1");
		}
}
