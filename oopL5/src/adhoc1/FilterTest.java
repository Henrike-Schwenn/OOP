package adhoc1;

import java.util.*;

public class FilterTest {

	public static void main(String[] args) {
		ArrayList<Person> source = new ArrayList<Person>();
		source.add(new Person("Joe", 77.0));
		source.add(new Person("Bob", 90.2));
		source.add(new Person("Jenny", 44.2));
		source.add(new Person("Anna", 51.9));
		source.add(new Person("Peter", 84.3));
		
		Filter<Person> personFilter = new Filter<Person>(source);
		FilterPredicate<Person> hasShortFirstName = new PredicateShortFirstName();
		FilterPredicate<Person> isLeightweight = new PredicateLightweight();
		FilterPredicate<Person> hasPalindromeName = new PredicatePalindrome();
		List<Person> resultShort = personFilter.filter(hasShortFirstName);
		List<Person> resultLight = personFilter.filter(isLeightweight);
		List<Person> resultPalindrome = personFilter.filter(hasPalindromeName);
		for (Person person : resultShort) {
			System.out.println(person.getFirstName() + " has a short name.");
		}
		for (Person person : resultLight) {
			System.out.println(person.getFirstName() +" is lighter than 60.0 kg.");
		}
		for (Person person : resultPalindrome) {
			System.out.println(person.getFirstName() + " is a palindrome.");
		}
	}
}
