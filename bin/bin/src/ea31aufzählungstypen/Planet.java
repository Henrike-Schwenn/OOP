package ea31aufzählungstypen;

public enum Planet {
	MERKUR(0, 1), VENUS(0, 2), ERDE(1, 3), MARS(2, 4), JUPITER(101, 5), SATURN(292, 6), URANUS(29, 7), NEPTUN(18, 8);
	
	int numberOfMoons;
	int stepsFromSun;
	
	Planet(int numberOfMoons, int stepsFromSun) {
		this.numberOfMoons = numberOfMoons;
		this.stepsFromSun = stepsFromSun;
	}
	
	int getNumberOfMoons() {
		return numberOfMoons;
	}
	
	boolean isCloserToSunThan(Planet other) {
		if (this.stepsFromSun < other.stepsFromSun) {
			return true;
		} else {
			return false;
		}
	}
}
