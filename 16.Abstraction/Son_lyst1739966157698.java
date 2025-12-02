package codes.of.methods;

public class Son implements Father, Mother, Grandpa, Grandma {
	
	@Override
	public void tabla() {
		
		System.out.println(Grandpa.surname);
		
		System.out.println("Son plays tabla");
	}
}
