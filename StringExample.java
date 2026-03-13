package module2programs;
public class StringExample {
	public static void main(String[] args) {
		String s= "Selenium";
		String s5="selenium";
		int c = s.length();
		System.out.println("Length of the string is: " +c);
		
		String us =s.toUpperCase();
		System.out.println("String in uppercase: " +us);
		
		String s1 = "AuToMation";
		System.out.println("String in lowercase: " +(s1.toLowerCase()));
		
        String s2 = "      Hello World";
        System.out.println("String before trim: " +s2);
 		System.out.println("String after trim: " +s2.trim());
 		
 		String s4 ="Automation";
 		System.out.println(s.concat(" " +s4));
 		boolean b1 = s.equals(s5);
 		System.out.println("Are the strings equal?" +b1);
 		System.out.println("Are the strings equal?" +s.equalsIgnoreCase(s5));
 		
	}

}
