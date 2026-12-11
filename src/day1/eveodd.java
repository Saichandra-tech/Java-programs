package day1;	
import java.util.Scanner;
public class eveodd {
	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		int n = sc.nextInt();
//		int n =256;
		if(n%2==0) {
			System.out.println("True");
		}
		else {
			System.out.println("False");
		}
	}
}
