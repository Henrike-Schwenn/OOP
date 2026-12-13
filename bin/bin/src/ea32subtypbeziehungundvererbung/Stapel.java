package ea32subtypbeziehungundvererbung;

public class Stapel extends ListWithInternalArray {
	
	public void expandInternalArray(int i) {
		super.expandInternalArray(i);
	}
	
	public void push(Object elem) {
		super.add(elem, internalArray.length-1);
	}

}
