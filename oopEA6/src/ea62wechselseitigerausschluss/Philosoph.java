// Noch verbuggt, Verklemmungen werden nicht erkannt.

package ea62wechselseitigerausschluss;

import java.lang.Math;

public class Philosoph extends Thread {
	String name;
	Tisch tisch;
	Tisch.Stäbchen linkesStäbchen;
	Tisch.Stäbchen rechtesStäbchen;
	enum Zustände {
		PHILOSOPHIEREND, HUNGRIG, ESSEND
	}
	Zustände zustand;
	
	public Philosoph(String name, Tisch tisch, Tisch.Stäbchen linkesStäbchen, Tisch.Stäbchen rechtesStäbchen) {
		this.name = name;
		this.tisch = tisch;
		this.linkesStäbchen = linkesStäbchen;
		this.rechtesStäbchen = rechtesStäbchen;
		this.zustand = Zustände.PHILOSOPHIEREND;
	}
	
	@Override
	public void run() {
		try {
			while (this.zustand == Zustände.PHILOSOPHIEREND) {
				System.out.println(name + " ist jetzt " + this.zustand + ".");
				sleep((long)Math.random());
				this.zustand = Zustände.HUNGRIG;
				System.out.println(name + " ist jetzt " + this.zustand + ".");
				tisch.StäbchenNehmen(linkesStäbchen);
				System.out.println(name + " hat als linkes Stäbchen " + linkesStäbchen.stäbchenname + " genommen.");
				tisch.StäbchenNehmen(rechtesStäbchen);
				System.out.println(name + " hat als rechtes Stäbchen " + rechtesStäbchen.stäbchenname + " genommen.");
				this.zustand = Zustände.ESSEND;
				System.out.println(name + " ist jetzt " + this.zustand + ". Haps haps haps.");
				sleep((long)Math.random());
				tisch.StäbchenWeglegen(linkesStäbchen);
				System.out.println(name + " hat als linkes Stäbchen " + linkesStäbchen.stäbchenname + " weggelegt.");
				tisch.StäbchenNehmen(rechtesStäbchen);
				System.out.println(name + " hat als rechtes Stäbchen " + rechtesStäbchen.stäbchenname + " genommen.");
				this.zustand = Zustände.PHILOSOPHIEREND;
			}
		} catch (InterruptedException ie) {
			System.out.println(name + " hat sich verklemmt.");
		}	
	}
}
