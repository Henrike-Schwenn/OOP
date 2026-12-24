package beschreibenUndStartenVonThreads;

class Person {
	private String firstName;
	private String lastName;
	private double weight;
	private StringBuilder sb = new StringBuilder();
	private String reverseName;
	
	Person (String firstName, String lastName, double weight) {
		this.firstName = firstName;
		this.lastName = lastName;
		this.weight = weight;
		this.sb = new StringBuilder(firstName);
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
	
	String getReverseName() {
		reverseName = this.sb.reverse().toString();
		return reverseName;
	}
}
