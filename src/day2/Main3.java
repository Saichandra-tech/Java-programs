package day2;

import java.util.Arrays;

public class Main3 {
	public static void main(String[] args) {
	/*	int[][] a= {{2,1,4},{2,0,4}};
		System.out.println(Arrays.deepToString(a));
		*/
		int[][] a ={{1,2},{3,4}};
		int[][] b ={{1,2},{3,4}};
		System.out.println(Arrays.deepEquals(a,b));
		//for 3d arrays we use deep string and deep equals
	}
}
