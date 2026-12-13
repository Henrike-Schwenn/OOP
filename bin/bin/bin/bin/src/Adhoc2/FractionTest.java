package Adhoc2;

public class FractionTest {

	public static void main(String[] args) {
		Fraction bruch1 = new Fraction (1, 2);
		Fraction bruch2 = new Fraction (1, 4);
		Fraction bruch3 = bruch1.getProductOfThisAnd(bruch2);
		System.out.println(bruch1.toString());
		System.out.println(bruch2.toString());
		System.out.println(bruch3.toString());
	}
}
