package adhoc2;

public class Dog implements Weighable {
	
	private double weight;
	private String name;
	private String breed;
	private int age;
	
	public Dog(String name, int age, double weight, String breed) {
		this.name = name;
		this.age = age;
		this.weight = weight;
		this.breed = breed;
	}
	
	public double getWeight() {
		System.out.println(weight + " kg");
		return weight;
	}
}
