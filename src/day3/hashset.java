package day3;
import java.util.HashSet;
public class hashset {
	public static void main(String[] args) {
		HashSet<Integer> h=new HashSet<>();
		HashSet<Integer> j=new HashSet<>();
		h.add(10);
		h.add(20);
		h.add(30);
		j.add(5);
		j.add(10);
		j.add(15);
		System.out.println(h);
		System.out.println(j);
		j.addAll(h);
		System.out.println(j);//after adding we are printing again
		h.add(null);
		System.out.println(h);
		System.out.println(h.size());
		System.out.println(j.size());
		System.out.println(j.retainAll(h));
		System.out.println(j.contains(398));
		System.out.println(j.isEmpty());
		
		
	}
}
