package day3;
import java.util.*;
public class collec {
	public static void main(String[] args) {
		ArrayList<Integer> a = new ArrayList<>();
		ArrayList<Integer> b= new ArrayList<>();
		a.add(10);
		a.add(20);
		a.add(1,10);
		a.remove(0);
		b.add(10);
		b.add(30);
		b.add(20);
		System.out.println(a.add(30));
		a.remove(Integer.valueOf(30));
		a.add(40);
//		a.retailAll(Arrays.asList(20,40));
		System.out.println(a);
		System.out.println(b);
		a.retainAll(b);//if same apears like intersection changes happens in a
		b.retainAll(a);
//		a.retailAll(Arrays.asList(20,40))
		System.out.println(a);
		System.out.println(b);
		a.retainAll(Arrays.asList(20,40));//from the list given like 20,40 here it checks intersection with a and prints
		System.out.println(a);
		
	}
}
