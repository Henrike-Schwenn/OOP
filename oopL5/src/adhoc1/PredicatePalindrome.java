package adhoc1;

public class PredicatePalindrome implements FilterPredicate<Person>{
	@Override
	public boolean isMatching(Person candidate) {
		return candidate.getReverseName() == candidate.getFirstName();
	}

}
