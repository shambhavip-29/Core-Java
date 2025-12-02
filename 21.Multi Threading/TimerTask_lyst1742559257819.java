
public class TimerTask extends Thread {

	@Override
	public void run() {

		try {
			for (int i = 1; i <= 10; i++) {
				System.out.println("Countdown " + i);
				Thread.sleep(1000);
			}
		} catch (Exception e) {
		}
		
	}
}
