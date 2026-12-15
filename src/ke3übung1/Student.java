package ke3übung1;

/**
 * @author Carsten Frese
 * Mentoriat 1618 KE 3
 * Uebungen
 *
 */
public class Student extends Person{
	
	private int matrikel;
		
	// korrekter Konstruktor
	public Student(String preName, String lastName, int matrikel) {
		super(preName, lastName);
		this.matrikel = matrikel;
	}	
	
	
	
}
