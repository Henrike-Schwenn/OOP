package ea23;

public class BinaryTree {
	
	private static class BinaryNode {
		private BinaryNode leftSon, rightSon;
		private int value;
		public BinaryNode(int value) {
			this.value = value;
		}
		public BinaryNode() {
		}
	}
	
	private BinaryNode root;
	
	public BinaryTree() {
	}
	
	public BinaryTree(int value) {
		this.root = new BinaryNode(value);
	}
	
	public boolean contains(int value) {
		if (value == root.value) {
			return true;
		} else {
			if (value < root.value) {
				if (root.leftSon == null) {
					return false;
				} else {
					root = root.leftSon;
					return contains(value);
				}
			} else {
				if (root.rightSon == null) {
					return false;
				} else {
					root = root.rightSon;
					return contains(value);
				}
			}
		}
	}
	
	public void insert(int value) {
		if (value != root.value) {
			if (value < root.value) {
				if (root.leftSon == null) {
					BinaryNode n = new BinaryNode(value);
					root.leftSon = n;
				} else {
					root = root.leftSon;
					insert(value);
				}
			} else {
				if (root.rightSon == null) {
					BinaryNode n = new BinaryNode(value);
					root.rightSon = n;
				} else {
					root = root.rightSon;
					insert(value);
				}
			}
		}
	}
	
	public void inorder() {
		BinaryNode m = new BinaryNode();
		while (root != null) { //Solange der Wert des Wurzelknotens nicht leer ist
			System.out.println(root.value); //Wert des Wurzelknotens ausgeben
			while (root.leftSon != null) { //Solange die Wurzel einen linken Sohn hat, zum linken Sohn gehen und dessen Wert ausgeben. Stoppt beim beim Wurzelknoten des untersten Teilbaums ganz link
				if (root.rightSon != null && root.leftSon.rightSon == null) { // Jeweils den letzten Knoten mit einem rechten Sohn im Pfad festhalten, damit man dorthin zurückspringen kann
					m = root;
				}
				root = root.leftSon;
			} System.out.println(root.leftSon.value); // Wert des untersten linken Knotens ausgeben
				if (root.rightSon.rightSon != null) { // Falls dieser unterste linke Knoten einen rechten Sohn hat, zu diesem gehen und dessen linken Teilbaum nach unten durchlaufen
					root = root.rightSon.rightSon;
					inorder();
				} else {
					root = m.rightSon; { //Den Pfad entlang wieder nach oben gehen, bis zum untersten Knoten mit einem rechten Sohn, und den linken Teilbaum dessen rechten Sohnes durchlaufen
					inorder();
					}
				}
		}
	}
}
