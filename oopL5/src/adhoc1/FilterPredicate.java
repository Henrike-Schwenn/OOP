package adhoc1;

public interface FilterPredicate<T> {
	boolean isMatching(T candidate);
}
