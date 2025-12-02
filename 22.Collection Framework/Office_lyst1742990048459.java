import java.util.ArrayDeque;
import java.util.Queue;

public class Office {
	
	public static void main(String[] args) {
		
		ArrayDeque<Object> q = new ArrayDeque<Object>();
		
		q.add("Mango");
		q.add("Melon");
		q.add("Apple");
		q.add("Cherry");
		q.add("Strawberry");
		q.add("Apple");
		q.add("Litchy");
		
		q.removeFirstOccurrence("Apple");
		System.out.println(q);
	}
}




