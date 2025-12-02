import java.util.ArrayList;
import java.util.List;

public class Home {

	public static void main(String[] args) {

		Car c1 = new Car("Wagon R", "Gray");
		Car c2 = new Car("Swift", "Red");
		Car c3 = new Car("Baleno", "Blue");
		Car c4 = new Car("Ertiga", "Red");
		Car c5 = new Car("Innova", "Black");

		ArrayList<Car> l = new ArrayList<Car>();

		l.add(c1);
		l.add(c2);
		l.add(c3);
		l.add(c4);
		l.add(c5);

		for (int i = 0; i < l.size(); i++) {
			if(l.get(i).color.equals("Red"))
				System.out.println(l.get(i).name);
		}
	}
}
