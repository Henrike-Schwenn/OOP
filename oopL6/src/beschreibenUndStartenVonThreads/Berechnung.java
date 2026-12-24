package beschreibenUndStartenVonThreads;

public class Berechnung extends Person implements Runnable {
	private int ferienbandenfaktor;
	
	Berechnung (String firstName, String lastName, double weight, int ferienbandenfaktor) {
		super(firstName, lastName, weight);
		this.ferienbandenfaktor = ferienbandenfaktor;
	}
	
	public int berechne() {
		System.out.println(this.getFirstName() + " " + this.getLastName() + " hat einen Ferienbandenfaktor von " + ferienbandenfaktor + ". Was sagt uns das? Keine Ahnung.");
		return ferienbandenfaktor;
	}
	
	@Override
	public void run() {
		berechne();
	}

}
