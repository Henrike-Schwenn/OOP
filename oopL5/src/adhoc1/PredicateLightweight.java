package adhoc1;

class PredicateLightweight implements FilterPredicate<Person> {
	@Override
	public boolean isMatching(Person candidate) {
		double weight = candidate.getWeight();
		return weight < 60.0;
	}

}
