package module2programs;
public class StringExample2 {

	public static void main(String[] args) {
		String s ="Selenium Automation";
		boolean b1 = s.contains("Selenium");
		System.out.println("Is String " +s+ " contains Selenium: " +b1);
		System.out.println(s.substring(9));
		System.out.println(s.substring(10, 13));
        boolean b2 = s.matches("(.)*n");
        System.out.println(b2);
        boolean b3 = s.matches("s(.)*");
        System.out.println(b3);
        System.out.println(s.charAt(5));
        String s1="man";
        String s2="Manual Automation Course";
       System.out.println( s1.replace('m', 'p'));
       System.out.println(s2.replaceAll("[a-z]", "A"));
       System.out.println(s2.charAt(0));
	}

}
