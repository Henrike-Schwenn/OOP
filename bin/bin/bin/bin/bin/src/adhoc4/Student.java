package adhoc4;

public class Student extends Person {
	private int matriculationNumber;
	
	Student(String name, int matriculationNumber) {
		super(name);
		this.matriculationNumber = matriculationNumber;
	}
}
