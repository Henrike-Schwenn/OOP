package ea41parametrisiertetypen;

public class Test {

	public static void main(String[] args) {
		BinaryTree<String> textbaum = new BinaryTree<String>("m");
		System.out.println(textbaum.getRoot());
		textbaum.insert("f");
		System.out.println(textbaum.contains("f"));
	}

}
