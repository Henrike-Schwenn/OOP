package Adhoc4;

public class ToyTest {

	public static void main(String[] args) {
		Toy Dice = new Toy();
		Dice.print();
		Rubberduck Quietschie = new Rubberduck();
		Quietschie.print();
		ToyFactory.getToy(null);
		ToyFactory.getToy("TeddyBear");
		ToyFactory.getToy("Lego");
	}

}
