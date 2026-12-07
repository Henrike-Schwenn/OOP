package adhoc1;

class PredicateShortFirstName implements FilterPredicate<Person> {
	@Override
	public boolean isMatching(Person candidate) {
		return candidate.getFirstName().length() < 5;
	}
}
