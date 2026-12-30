package ea62wechselseitigerausschluss;

public class Philosophenproblem {

	public static void main(String[] args) throws InterruptedException {
		Tisch tisch = new Tisch();
		Philosoph nietzsche = new Philosoph("Friedrich Nietzsche", tisch, tisch.s1, tisch.s5);
		Philosoph platon = new Philosoph("Platon", tisch, tisch.s2, tisch.s1);
		Philosoph ahrendt = new Philosoph("Hannah Arendt", tisch, tisch.s3, tisch.s2);
		Philosoph russel = new Philosoph("Bertrand Russel", tisch, tisch.s4, tisch.s3);
		Philosoph descartes = new Philosoph("René Descartes", tisch, tisch.s5, tisch.s4);
		
		nietzsche.start();
		platon.start();
		ahrendt.start();
		russel.start();
		descartes.start();
	}
}
