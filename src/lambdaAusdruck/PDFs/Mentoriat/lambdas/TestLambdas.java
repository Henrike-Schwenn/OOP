

import java.util.Arrays;
import java.util.List;

public class TestLambdas {
	// Übergabe eines LA
	public int search(List<Integer> list, Filter p) {
		return p.find(list);
	}

	public static void main(String[] args) {
		List<Integer> Intlist =  Arrays.asList(34,-5,12, 200, -345, 33, 68,0);
		TestLambdas test = new TestLambdas();
		Filter filter1 = (List<Integer> bla) -> {
		int max = Integer.MIN_VALUE;
		for (Integer inhalt : bla) {
			if (inhalt > max) {
				max = inhalt;
			}
		}
		return max;};
		System.out.println("Maximum = " + test.search(Intlist, filter1));
	}

}
