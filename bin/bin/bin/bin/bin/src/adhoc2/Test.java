package adhoc2;

public class Test {

	public static void main(String[] args) {
		Letter brief = new Letter(5, "blindtext");
		brief.getWeight();
		brief.getContent();
		Parcel paket = new Parcel(300, "Büchse der Pandora");
		paket.getWeight();

	}

}
