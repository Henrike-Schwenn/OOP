package ea41parametrisiertetypen;

public class BinaryTree<T extends Comparable<T>> {
	private BinaryNode<T> root;
	
	public BinaryTree(T value) {
		this.root = new BinaryNode<T>(value);
		}
	
	public BinaryTree() {
	}
	
	public int compareTo(T o) {
		return this.compareTo(o);
	}
	
	public boolean contains(T value) { // Fehler bei der Rückgabe. Aber wo?
		int c = value.compareTo(root.value);
		if (root == null) {
			return false;
		} else if (c == 0) {
			return true;
		} else if (c < 0) {
			if (root.leftSon == null) {
				return false;
			} else {
				root = root.leftSon;
				contains(value);
			}
		} else if (c > 0) {
			if (root.rightSon == null) {
				return false;
			} else {
				root = root.rightSon;
				contains(value);
			}
		}
	}
	
	public void insert(T value) {
		int c = value.compareTo(root.value);
		if (c == 0) return;
		if (c < 0) {
			if (root.leftSon == null) {
				root.leftSon = new BinaryNode<T>(value);
			} else {
				root = root.leftSon;
				insert(value);
			}
		} else {
			if (root.rightSon == null) {
				root.rightSon = new BinaryNode<T>(value);
			} else {
				root = root.rightSon;
				insert(value);
			}
		}
	}
	
	public void inorder() {
		if (root == null) return;
		root.inorder();
	}
	
	public T getRoot() {
		return root.getValue();
	}

	
	private static class BinaryNode<T extends Comparable<T>>{
		private BinaryNode<T> leftSon, rightSon;
		private T value;
		
		public BinaryNode(T value) {
			this.value = value;
		}
		
		public int compareTo(T o) {
			return this.compareTo(o);
		}
		
				
		public void inorder() {
			if (leftSon != null) {
			leftSon.inorder();
			}
			System.out.println(value);
			if (rightSon != null) {
			rightSon.inorder();
			}
		}
		
		public T getValue() {
			return value;
		}

	}
}
 