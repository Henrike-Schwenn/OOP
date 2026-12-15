package ke3übung1;

/**
 * @author Carsten Frese
 * Mentoriat 1618 KE 3
 * Uebung 1
 *
 */
public class Person {
	
	private String preName;
	private String lastName;
	
	public Person(String preName, String lastName) {
		//super();
		this.preName = preName;
		this.lastName = lastName;
	}
	public void printInfo() {
		System.out.println("Ich bin eine Methode der Klasse Person!");
	}	
}
