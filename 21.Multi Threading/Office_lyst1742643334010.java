
public class Office {
	
	public static void main(String[] args) {
		
		Radio r = new Radio();
		
		Shruti s = new Shruti(r);
		Tanmay t = new Tanmay(r);
		Abhiraj a = new Abhiraj(r);
		
		s.start();
		t.start();
		a.start();
	}
}
