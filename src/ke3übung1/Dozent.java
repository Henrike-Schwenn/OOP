package ke3übung1;

public class Dozent extends Mitarbeiter {
	
	private String lehrauftrag;
	
	public Dozent(String preName, String lastName, int mitarbeiterID, String lehrauftrag) {
		super(preName, lastName, mitarbeiterID);
		this.lehrauftrag = lehrauftrag;
	}
}
