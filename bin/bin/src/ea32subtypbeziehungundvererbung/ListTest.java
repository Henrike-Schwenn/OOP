package ea32subtypbeziehungundvererbung;

public class ListTest {

	public static void main(String[] args) {
		
		ListWithInternalArray liste = new ListWithInternalArray();
		liste.add("element", 0);
		System.out.println(liste.internalArray[0]);
		liste.add("element 2", 1);
		System.out.println(liste.internalArray[1]);
		System.out.println(liste.internalArray.length);
		liste.add("blub", 0);
		System.out.println(liste.internalArray[0]);
		System.out.println(liste.internalArray[1]);
		System.out.println(liste.internalArray[2]);
		System.out.println(liste.internalArray.length);
	}
}
