package Adhoc4;

public class ToyFactory {
	public static String getToy (String name) {
		try {
			switch (name) {
				case "Toy":
					Toy toy = new Toy();
					break;
				case "Rubberduck":
					Rubberduck duckie = new Rubberduck();
					break;
				case "TeddyBear":
					TeddyBear kuddel = new TeddyBear();
					break;
				case "PlasticCar":
					PlasticCar gustav = new PlasticCar();
					break;
				default:
					throw new NoSuchToyException("Haben wir nicht");
				} System.out.println(name);
			} catch (NullPointerException e) {
				System.out.println("Wir können nicht das Nichts produzieren.");
			} catch (NoSuchToyException e) {
				System.out.println("Können wir nicht produzieren.");
			}
		return name;
	}
}
