package adhoc1;

class Person {
	private String firstName;
	private String lastName;
	private double weight;
	
	Person (String firstName, String lastName, double weight) {
		this.firstName = firstName;
		this.lastName = lastName;
		this.weight = weight;
	}
	
	Person (String firstName, double weight){
		this.firstName = firstName;
		this.weight = weight;
	}
	
	String getFirstName() {
		return this.firstName;
	}
	
	String getLastName() {
		return this.lastName;
	}
	
	double getWeight() {
		return this.weight;
	}
}
