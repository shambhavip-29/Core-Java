
public class Shruti extends Thread {
	
	Radio r;
	
	public Shruti(Radio r) {
		this.r = r;
	}

	@Override
	public void run() {
		r.play(91.1F);
	}
}
