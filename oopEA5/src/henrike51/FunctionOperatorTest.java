package henrike51;

public class FunctionOperatorTest {

	public static void main(String[] args) {
		FunctionOperator operator = new FunctionOperator();
		
		IntIntFunction f1 = new IntIntFunction() { //Instanz f1 einer anonymen Klasse
			@Override
			public int perform(int input) {
				return input-1;
			}
		};
		
		System.out.println(operator.operate(f1, 10, -10));
	}

}
