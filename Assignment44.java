package module2programs;

import java.util.Scanner;

public class Assignment44 {

	public static void main(String[] args) {
		
		Scanner sc =new Scanner(System.in);
		System.out.println("Enter your age");
		int age = sc.nextInt();
		
		assert(age>18):"You are not eligible to vote";
		System.out.println("You are eligible to vote");
        sc.close();
	}

}
