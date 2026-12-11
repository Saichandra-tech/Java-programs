package day2;
import java.util.Arrays;
public class rev {
	public static void main(String[] args) {
	/*	int[] arr = {10,20,30,40,50};
		int left =0;
		int right = arr.length-1;
		while(left<right){
			System.out.println(left + " " + right);
			int temp = arr[left];
			arr[left] =arr[right];
			arr[right] = temp;
			left++;
			right--;
		}
		System.out.println(Arrays.toString(arr));*/
		char[] s ="hello".toCharArray();
		int left =0;
		int right =s.length-1;
		while(left<right) {
			char temp =s[left];
			s[left++]=s[right];
			s[right--]=s[left];
		}
		System.out.println(s);
		
	}
}
