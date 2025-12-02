
public class Home {

	public static void main(String[] args) {
		
		Dog d1 = new Dog();
		Dog d2 = new Dog();
		
		d1.name = "Bruno"; d1.gender = "Female";
		d2.name = "Arrow"; d2.gender = "Male";
		
		System.out.println(d1.name);
		System.out.println(d1.gender);
		System.out.println(d2.name);
		System.out.println(d2.gender);
	}

}
