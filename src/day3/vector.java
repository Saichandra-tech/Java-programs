package day3;
import java.util.*;
public class vector {
	public static void main(String[] args) {
		Vector<Integer> v = new Vector<>();
		v.add(10);
		v.add(1,20);
		v.add(2,30);
		System.out.println(v.get(0));
		v.set(0,5);
		v.remove(0);
//		v.remove("30");
		System.out.println(v.contains(20));
		System.out.println(v.indexOf(30));
		System.out.println(v.lastIndexOf(20));
		System.out.println(v.isEmpty());
		
		System.out.println(v);
	}

}
