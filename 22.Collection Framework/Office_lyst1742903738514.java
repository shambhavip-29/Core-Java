import java.util.HashSet;
import java.util.LinkedHashSet;
import java.util.TreeSet;

public class Office {
	
	public static void main(String[] args) {
		
		HashSet<String> s = new HashSet<String>();
//		LinkedHashSet<String> s = new LinkedHashSet<String>();
//		TreeSet<String> s = new TreeSet<String>();
		
		s.add("Mango");
		s.add("Cherry");
		s.add("Melon");
		s.add("Strawberry");
		s.add("Litchy");
		
		System.out.println(s);
		System.out.println(s.contains("Apple"));
		s.remove("Melon");
		s.clear();
		System.out.println(s.size());
	}
}




