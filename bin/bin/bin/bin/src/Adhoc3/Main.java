package Adhoc3;

public class Main {

	public static void main(String[] args) {
		int [] beliebig = new int [10]; 
		beliebig[0] = 235;
		beliebig[1] = 34;
		beliebig[2] = 24;
		beliebig[3] = 1;
		beliebig[4] = -45;
		beliebig[5] = -9;
		beliebig[6] = 0;
		beliebig[7] = 35;
		beliebig[8] = 3;
		beliebig[9] = 24;
		java.util.Arrays.parallelSort(beliebig);
		String b = java.util.Arrays.toString(beliebig);
		System.out.print(b);
	}
}
