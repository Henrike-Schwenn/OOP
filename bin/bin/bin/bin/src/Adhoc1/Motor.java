package Adhoc1;

public class Motor {
    boolean running = false;
    public void start() {
        if(this != null) {
            this.running = true;
        } else {
            System.out.println("Diesen Motor kenne ich nicht.");
        }
    }
}
