package day2;

import java.util.Arrays;
//mismatch
public class Main2 {
	public static void main(String[] args) {
		int[] a= {10,20,30};
		int[] b = {10,20,30};
		System.out.println(Arrays.mismatch(a, b));
		// return's -1 if everything matched
		// t gives index where it mismatched
	}
}
