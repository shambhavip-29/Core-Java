import java.util.Scanner;

public class Home {

	public static void main(String[] args) {
		
		int numbers[] = new int[10];
		Scanner s = new Scanner(System.in);
		
		for (int i = 0; i < numbers.length; i++) {
			System.out.println("Enter number:");
			numbers[i] = s.nextInt();
		}
		
		System.out.println("Even Array Elements: ");
		for (int i = 0; i < numbers.length; i++) {
			if(numbers[i]%2 == 0)
				System.out.println(numbers[i]);
		}
		
		
	}
}
