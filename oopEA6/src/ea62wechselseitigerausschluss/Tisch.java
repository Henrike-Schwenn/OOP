package ea62wechselseitigerausschluss;

public class Tisch {
	Stäbchen s1 = new Stäbchen("Stäbchen 1");
	Stäbchen s2 = new Stäbchen("Stäbchen 2");
	Stäbchen s3 = new Stäbchen("Stäbchen 3");
	Stäbchen s4 = new Stäbchen("Stäbchen 4");
	Stäbchen s5 = new Stäbchen("Stäbchen 5");
	
	public class Stäbchen {
		String stäbchenname;
		boolean verfügbar;
		
		Stäbchen(String stäbchenname) {
			this.stäbchenname = stäbchenname;
			this.verfügbar = true;
		}
	}
	
	public synchronized void StäbchenNehmen(Stäbchen s) {
		if (s.verfügbar == true) {
			s.verfügbar = false;
		}
	}
	
	public synchronized void StäbchenWeglegen(Stäbchen s) {
		if (s.verfügbar == false) {
			s.verfügbar = true;
			this.notifyAll();
		}
	
	}
}
