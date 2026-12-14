package henrike52;

public class EggTimerModel {
    // vorgesehene Gesamtlaufzeit in Sekunden
    private int totalTimeInSeconds;

    // bereits verstrichene Zeit in Sekunden
    private int elapsedTimeInSeconds;

    // initialisiert eine neue Instanz dieser Klasse für die angegebene Laufzeit
    public EggTimerModel(int totalTimeInSeconds) {
        this.totalTimeInSeconds = totalTimeInSeconds;
    }

    // liefert den Zeitanteil, der bereits verstrichen ist
    public double getElapsedPart() {
        return (double) elapsedTimeInSeconds / totalTimeInSeconds;
    }

    // erhöht die bereits verstrichene Zeit um eine Sekunde
    public void increaseElapsedTime() {
        elapsedTimeInSeconds++;
    }
}
