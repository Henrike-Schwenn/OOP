package ke3übung1;

public class Test {

	public static void main(String[] args) {
		Person blob = new Person("Blob", "Blaumann");
		blob.printInfo();
		Student kati = new Student("Katharina" , "Chaos", 12345);
		kati.printInfo();
		Mitarbeiter rodemann = new Mitarbeiter("Fürchterliche", "Frau Rodemann", 666);
		rodemann.printInfo();
		Dozent brack = new Dozent("Lehrer", "Brack", 456, "Alles, was pädagogisch wertvoll ist");
		brack.printInfo();
	}

}
