package ea22;

public class Stack {
	int size; // Variable size für die Kapazität des Stacks
	int f; // Variable f für die Anzahl der im Stack enthaltenen Elemente dient auch als Position für das oberste Element.
	String top;
	String [] a;
	Stack(int size) {
		this.size = size;
		this.f = 0;
		this.a = new String [size];
		this.top = this.a[f];
	}
	public Stack push(String s) {
		try {
			if (this.f < this.size) {
				this.a[f] = s;
				this.top = this.a[f];
				this.f++;
			} else {
				System.out.println("Der Stapel ist schon voll.");
			}
		} catch (ArrayIndexOutOfBoundsException e) {
			System.out.println("Bitte geben Sie einen Wert ein.");
		}
		return this;
	}
	public String peek() {
		if (f == 0) throw new java.util.NoSuchElementException();
		System.out.println(this.top);
		return this.top;
	}
	public Stack pop() {
		if (this.f == 0) throw new java.util.NoSuchElementException();
		this.f--;
		this.top = this.a[f-1];
		this.a[f] = null;
		return this;
	}
	public String toString() {
		String rep = "";
		for (int i=size-1; i>=0; i--) {
			rep = rep + "Element an Position " + i + ": " + a[i] + "\n";
		}
		System.out.print(rep);
		return rep;
	}
}
