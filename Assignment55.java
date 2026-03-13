package module2programs;

import java.util.Arrays;

public class Assignment55 {

	public static void main(String[] args) {
		String s ="hello";
		char[] c= s.toCharArray();
		
		for (int i=0;i<c.length;i++)
		{
		System.out.println(c[i]);	
		}
		System.out.println(Arrays.toString(c));	
	}

}
