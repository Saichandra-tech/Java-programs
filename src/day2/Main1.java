package day2;

import java.util.Arrays;

public class Main1 {
	public static void main(String[] args) {
		/*int[] a= {10,20};
		int[] b = {10,30};
		System.out.println(Arrays.compare(a, b));*/
		// The above returns -1 because b is greater
		int[] a= {40,20};
		int[] b = {10,30};
		System.out.println(Arrays.compare(a, b));
		// the above a is greater than b so return 1
		// if a and b are equal it returns 0
		
	}
}