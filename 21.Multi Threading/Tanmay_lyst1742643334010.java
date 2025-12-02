
public class Tanmay extends Thread {
	
	Radio r;
	
	public Tanmay(Radio r) {
		this.r = r;
	}

	@Override
	public void run() {
		r.play(98.3F);
	}
}
