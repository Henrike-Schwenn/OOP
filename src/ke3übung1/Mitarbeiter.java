package ke3übung1;

public class Mitarbeiter extends Person {
	
	private int mitarbeiterID;
	
	public Mitarbeiter(String preName, String lastName, int mitarbeiterID) {
		super(preName, lastName);
		this.mitarbeiterID = mitarbeiterID;
	}
}
