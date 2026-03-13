package module2programs;

import java.util.Arrays;
import java.util.Scanner;

public class ArrayExample {

	public static void main(String[] args) {
		Scanner s1 =new Scanner(System.in);
		System.out.println("Enter the length of an array");
		int[] empid = new int[s1.nextInt()]; 
		for (int i=0;i<empid.length;i++)
		{
			System.out.println("Enter the values of array at indexing "+i);	
			empid[i]=s1.nextInt();
		}
		System.out.println(Arrays.toString(empid));

	}

}
