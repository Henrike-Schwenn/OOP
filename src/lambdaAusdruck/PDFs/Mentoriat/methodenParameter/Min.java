package ke5.methodenParameter;




public class Min implements Filter {

	
	@Override
	public int find(List<Integer> list) {
		int min = Integer.MAX_VALUE;
		for (Integer inhalt : list) {
			if (inhalt < min) {
				min = inhalt;
			}
		}
		return min;
	}

}
