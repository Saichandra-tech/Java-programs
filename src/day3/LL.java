package day3;
import java.util.*;
public class LL {
	public static void main(String[] args) {
		
	LinkedList<Integer> a= new LinkedList<>();
	LinkedList<Integer> b= new LinkedList<>();
	a.add(10);
	a.add(20);
	a.add(30);
	a.add(3,40);
	System.out.println(a.set(3, 50));//set is for update
//	int l = a.get(Arrays.valueOf(40));
	System.out.println(a.lastIndexOf(50));//gets the index value
	a.addFirst(5);
	System.out.println(a);
	System.out.println(a.size());
	b.addAll(a);//copies all the elements from a
	//b.clear();//clears the linkedlist donot keep any values
	//b.removeAll(a);//it removes all the elements of b which are in a
	System.out.println(b);
	System.out.println(b.contains(50));//checks wheater elmt is there or not
//	System.out.println(l);
	}
}
