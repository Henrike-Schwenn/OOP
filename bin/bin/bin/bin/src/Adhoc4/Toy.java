package Adhoc4;

public class Toy {
	String name;
	Toy() {
		this.name = getClass().getSimpleName();
	}
	public String print() {
		System.out.println(name);
		return name;
	}
}
