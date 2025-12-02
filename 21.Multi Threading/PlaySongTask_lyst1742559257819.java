
public class PlaySongTask extends Thread {
	
	@Override
	public void run() {
		try {
			for (int i = 1; i <= 10; i++) {
				System.out.println("Playing " + i);
				Thread.sleep(1000);
			}
		} catch (Exception e) {
		}
	}
}