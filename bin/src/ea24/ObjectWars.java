package ea24;

public class ObjectWars implements Playable {
	private double version = 1.0;

    public void playGame() {
        System.out.println("Running ObjectWars, Version " + version);
    }

    public void update() {
        version = version + 0.1;
    }
}
