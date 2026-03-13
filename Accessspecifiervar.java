package module2programs;
//accessing variables from within the class
public class Accessspecifiervar {
	public static int c=30;           //static public variable
	protected static int b=20;       //static protected variable
	private int a =10;              //non-static private variable
	static int d=40;                //static default variable
			public void m2()
	{
			System.out.println("Accessing access specifier variables from non static method");
			System.out.println(a);
			System.out.println(b);
			System.out.println(c);
			System.out.println(d);
			}
	public static void main(String[] args) {
		Accessspecifiervar obj = new Accessspecifiervar();
		System.out.println("Accessing access specifier variables from static method");
		System.out.println(obj.a);   //accessing non-static private variable
		System.out.println(b);      //accessing static protected private variable
		System.out.println(c);     //accessing static public variable
		System.out.println(d);    //accessing static default variable
		obj.m2(); 
	}

}
