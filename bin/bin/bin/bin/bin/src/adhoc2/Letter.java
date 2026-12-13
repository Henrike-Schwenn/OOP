package adhoc2;

public class Letter extends PostalItem implements Weighable, Printable {
	
	public Letter(double weight, String content) {
		super(weight, content);
	}
	
	public String getContent() {
		System.out.print(content);
		return content;
	}

}
