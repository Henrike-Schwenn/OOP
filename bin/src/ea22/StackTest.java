package ea22;

public class StackTest {
	public static void main(String[] args) {
		Stack storycubes = new Stack(10);
		System.out.println(storycubes.f);
		String ex = "exclamation-person";
		String rat = "rat";
		storycubes.push(ex);
		System.out.println(storycubes.f);
		storycubes.peek();
		storycubes.push(rat);
		storycubes.peek();
		System.out.println(storycubes.f);
		System.out.println(storycubes.a[0]);
		System.out.println(storycubes.a[1]);
		storycubes.toString();
		storycubes.pop();
		System.out.println(storycubes.a[0]);
		System.out.println(storycubes.a[1]);
		storycubes.peek();
		storycubes.toString();
	}
}
