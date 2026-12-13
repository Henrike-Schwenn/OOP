package Adhoc2;

public class Fraction {
	private int numerator;
    private int denominator;
    Fraction (int numerator, int denominator) {
       this.numerator = numerator;
       this.denominator = denominator;
       if (denominator == 0) throw new IllegalArgumentException();         
    }
    public Fraction getProductOfThisAnd(Fraction f) {
    	Fraction product = new Fraction(this.numerator*f.numerator, this.denominator*f.denominator);
    	return product;
    }
    public String toString() {
    	String n = String.valueOf(numerator);
    	String d = String.valueOf(denominator);
    	String q = n + "/" + d;
    	return q;
    }
}
