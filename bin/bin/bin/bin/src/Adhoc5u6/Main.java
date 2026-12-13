package Adhoc5u6;

public class Main {

	public static void main(String[] args) {
		Person Bernd = new Person("Bernd, früher genannt Beate", 26072003);
		Person Baul = new Person("Baul, das Gehirn und der Computerexperte", 26072003);
		Person Bröckchen = new Person ("Billy, genannt Bröckchen", 26072003);
		Person Babsi = new Person ("Babsi, das Mädchen", 26072003);
		Person Bambi = new Person ("Bambi, der Hund", 26072003);
		LinkedListFeu Ferienbande = new LinkedListFeu();
		Ferienbande.addLast(Bernd);
		Ferienbande.addLast(Baul);
		Ferienbande.addLast(Bröckchen);
		Ferienbande.addLast(Babsi);
		Ferienbande.addLast(Bambi);
		System.out.println(Ferienbande.size());
		Ferienbande.getLast();
		LinkedListFeu leer = new LinkedListFeu();
		System.out.println(leer.size());
	}

}
