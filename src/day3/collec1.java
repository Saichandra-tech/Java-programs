package day3;
import java.util.*;
public class collec1 {
	public static void main(String[] args) {
		  ArrayList<String> languages = new ArrayList<>();
		        // 2. Add elements
		        languages.add("Java");
		        languages.add("Python");
		        languages.add("C++");
		        languages.add(1, "JavaScript"); // Insert at a specific index
		        // 3. Access an element
		        String first = languages.get(0); // Returns "Java"
		        // 4. Update an element
		        languages.set(2, "Go"); // Replaces "Python" with "Go"
		        // 5. Remove an element
		        languages.remove("C++"); // Remove by value
		        languages.remove(0);     // Remove by index
		        // 6. Loop through the list
		        for (String lang : languages) {
		            System.out.println(lang);
		        }
		 

	}
}
