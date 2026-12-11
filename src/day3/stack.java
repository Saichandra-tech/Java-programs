package day3;
import java.util.*;
public class stack {
	public static void main(String[] args) {
		Stack<Integer> s= new Stack<>();
		s.push(10);
		s.push(20);
		s.push(30);
		s.push(40);
		s.pop();
		System.out.println(s.peek());
		System.out.println(s.empty());
		System.out.println(s.isEmpty());
		System.out.println(s);
		System.out.println(s.size());
		//s.clear() -> clears all the elements in the stack
		System.out.println(s.contains(20));
	}
}
