
public class Radio {
	
	public void play(float freq) {
		
		try {
			for (int i = 1; i <= 10; i++) {
				System.out.println("Playing " + freq);
				Thread.sleep(1000);
			}
		} catch (Exception e) {
		}
	}
}
