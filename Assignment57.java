package module2programs;

import java.util.Arrays;
import java.util.Scanner;

public class Assignment57 {
    public static void main(String[] args) {

        Scanner s1 = new Scanner(System.in);

        System.out.println("Enter the length of an array");
        int[] array1 = new int[s1.nextInt()];

        for (int i = 0; i < array1.length; i++) {
            System.out.println("Enter the values of array1 at index " + i);
            array1[i] = s1.nextInt();
        }

        System.out.println(Arrays.toString(array1));

        int[] array2 = new int[array1.length];

        for (int j = 0; j < array2.length; j++) {
            System.out.println("Enter the values of array2 at index " + j);
            array2[j] = s1.nextInt();
        }

        System.out.println(Arrays.toString(array2));

        if (Arrays.equals(array1, array2)) {
            System.out.println("Both arrays are equal");
        } else {
            System.out.println("Both arrays are not equal");
        }

        s1.close();
    }
}
