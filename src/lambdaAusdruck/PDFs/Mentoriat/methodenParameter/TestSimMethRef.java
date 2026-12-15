


import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

/**
 * @author C. Frese
 * Beispiel soll Kurstext-Vorgehen zur Simulierung von Methodenparametern demonstrieren
 */
public class TestSimMethRef {
	
	//simulierte Übergabe eines Methoden-Parameters
	public int search(List<Integer> list, Filter p){
		return p.find(list);
	}
	public static void main(String[] args) {
		List<Integer> list =  Arrays.asList(34, 5, -12, 200, 345, 33, 68,0);		
		TestSimMethRef test = new TestSimMethRef();
		System.out.println("Minimum = " + test.search(list, new Min()));
		System.out.println("Maximum = " + test.search(list, new Max()));
		System.out.println("Mittelwert = " + test.search(list, new MeanValue()));
	}
}
