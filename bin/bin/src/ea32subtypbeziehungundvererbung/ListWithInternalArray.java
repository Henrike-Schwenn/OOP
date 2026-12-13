package ea32subtypbeziehungundvererbung;

public class ListWithInternalArray {
	Object [] internalArray = new Object[1];
	
	ListWithInternalArray() {
		this.internalArray = internalArray;
	}
	
	// Ersetzt internalArray um ein Array, das um i Positionen länger ist
	public void expandInternalArray(int i) {
		Object[] newArray = new Object[internalArray.length+i];
		for (int j = 0; j < internalArray.length; j++) {
			newArray[j] = internalArray[j];
		}
		internalArray = newArray;
	}
		
	public void add(Object elem, int index) {
		while (index >= internalArray.length) {
			expandInternalArray(1);
		}
		if (internalArray[index] == null) {
			internalArray[index] = elem;
		} else { // Falls angegebene Position belegt ist, die nachfolgenden Elemente nach hinten verschieben, um Position freizumachen
			expandInternalArray(1);
			for (int k = internalArray.length-1; k == index+1; k--) { // Hier versteckt sich ein Logikfehler
				internalArray[k] = internalArray[k-1];
			}
			internalArray[index] = elem;
		}
	}
	
	public Object getElementAt(int index) {
		return internalArray[index];
	}
	
	public Object removeElementAt(int index) {
		Object elem = internalArray[index];
		internalArray[index] = null;
		for (int i = index; i < internalArray.length-1; i++) {
			internalArray[i] = internalArray[i+1];
		}
		return elem;
	}
	
	public int getSize() {
		int size = 0;
		for (int i = 0; i < internalArray.length-1; i++) {
			if (internalArray[i] != null) {
				size++;
			}
		}
		return size;
	}
}
