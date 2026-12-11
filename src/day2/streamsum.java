package day2;

import java.util.Arrays;
//-> is the shorthand fucntion
public class streamsum {
public static void main(String[] args) {
	//int[] a = {10,20,30,40};
	/*
	 *int sum= Arrays.stream(a).sum();
	 *  System.out.println(sum);
	 *int min = Arrays.stream(a).min().orElse(0);
	 *  System.out.println(min);
	 *int max = Arrays.stream(a).max().orElse(0);
	 *   System.out.println(max); 
	 *double avg =Arrays.stream(a).average().orElse(0); 
	 *   System.out.println(avg);
	 */
	int[] a= {1,2,3,4,5,6,7,8};
	int[] even = Arrays.stream(a).filter(x->x%2==0).toArray();
	int[] odd = Arrays.stream(a).filter(x->x%2!=0).toArray();
	int cnt =(int)Arrays.stream(a).filter(x->x%2==0).count();
	long cnt1 = Arrays.stream(a).count();
	//or you can use long
	
	System.out.println(Arrays.toString(even));
	System.out.println(Arrays.toString(odd));
	System.out.println(cnt);
	System.out.println(cnt1);
	
}
}
