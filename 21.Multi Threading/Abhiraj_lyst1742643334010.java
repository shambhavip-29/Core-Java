
public class Abhiraj extends Thread {
	
	Radio r;
	
	public Abhiraj(Radio r) {
		this.r = r;
	}

	@Override
	public void run() {
		r.play(104.0F);
	}
}
