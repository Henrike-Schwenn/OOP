package adhoc2;

public class PostalItem implements Weighable {
	
	public double weight;
	public String content;
	
	public PostalItem(double weight, String content) {
		this.weight = weight;
		this.content = content;
	}
	
	public double getWeight() {
		System.out.println(weight + " g");
		return weight;
	}
}
