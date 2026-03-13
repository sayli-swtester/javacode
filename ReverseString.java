package module2programs;

class grandparent
{
	static void sub1()
			{System.out.println("grandParent method");
	         }
}
class parent extends grandparent
{
	static void sub()
			{System.out.println("Parent method");
			sub1();
	         }
}
public class ReverseString extends parent{
static void add()
	
	{
	System.out.println("child method");
	sub();		
	}
	
	public static void main(String args[])
	{ add();
	sub();
		
	}
}
