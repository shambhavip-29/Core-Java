import java.util.StringJoiner;

public class SJ {
	public static void main(String[] args) {
		
		StringJoiner j1 = new StringJoiner(" | "); //delimiter
		j1.add("Apple");
		j1.add("Banana");
		j1.add("Water Melon");
		System.out.println("Output j1: " + j1.toString());//1
		
			
		StringJoiner j2 = new StringJoiner(",", "{","}"); //delimiter, prefix and suffix
		j2.add("Pune");
		j2.add("Mumbai");
		j2.add("Surat");
		System.out.println("Output j2: " + j2); // 2
		
		
		
		StringJoiner j3 = new StringJoiner(",");
		System.out.println("Output j3: " + j3); //4
		
		StringJoiner j4 = new StringJoiner(", ", "[", "]");
		j4.add("Pune").add("Mumbai").add("Surat");
		System.out.println("Output j4: " + j4.toString());//5
		
		StringJoiner j5 = new StringJoiner(" | ");
		j5.add("Java").add("C++").add(".NET");
		
		StringJoiner j6 = new StringJoiner(" | ");
		j6.setEmptyValue("N/A");

		
		
		System.out.println("Lenth of String: " + j1.length());//Length of sentence includes space
		System.out.println("Hashcode of j1: " + j1.hashCode());//Hashcode
		System.out.println("If j1 and j2 are same or not: " + j1.equals(j2));//returns false 
		System.out.println("If j1 and j1 are same or not: " + j1.equals(j1));//returns true
		//System.out.println(j1.add("Pineapple")); O/P is = Apple, Banana, Water Melon, Pineapple
		System.out.println("Merged j1 and j2 elements: " + j1.merge(j2));
		System.out.println("Output of j5 (line 29): " + j5); //Java | C++ | .NET
		//j4.merge(j5);
		//System.out.println(j4.toString());
		System.out.println("Output of line 42: " + j4.merge(j5));
		System.out.println("Output of line 32: " + j6); 
	}

}
