package oops;

public class Protected {
	public static void main(String[] args) {
		Protected p = new Protected();
		Cricket c1 = p.new Cricket();
		c1.play();
	}
	
	protected class Cricket {
		void play() {
			System.out.println("playing cricket");
		}
	}
	 
}
