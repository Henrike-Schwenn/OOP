package adhoc4;

public class Professor extends Person{
	protected int earnings;
	
	Professor(String name, int earnings) {
		super(name);
		this.earnings = earnings;
	}
	
	Professor(String name) {
		this(name, 5500);
	}
	
	public void GetName() {
		System.out.println(this.name);
	}
}
