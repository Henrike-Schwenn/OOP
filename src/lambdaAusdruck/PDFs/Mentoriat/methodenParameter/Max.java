

import java.util.List;

public class Max implements Filter{
	@Override
	public int find(List<Integer> list) {
		int max = Integer.MIN_VALUE;
		for (Integer inhalt : list) {
			if (inhalt > max) {
				max = inhalt;
			}
		}
		return max;
	}
}
