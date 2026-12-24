

import java.util.List;

public class MeanValue implements Filter {
	@Override
	public int find(List<Integer> list) {
		int anz = 0;
		int sum = 0;
		for (Integer inhalt : list) {
			anz++;
			sum += inhalt;
		}
//		System.out.println("Summe: " + sum);
//		System.out.println("Anzahl: " + anz);
		return sum/anz;
	}
}
