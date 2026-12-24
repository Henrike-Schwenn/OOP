package spielDesLebens;

public class Welt {
	public final int MXG;
	private Wesen [][] felder;
	private Oberflaeche oberflaeche;
	
	Welt(int MXG) {
		this.MXG = MXG;
		felder = new Wesen [MXG] [MXG];
		for (int lPos = 0; lPos < MXG)
	}

}
