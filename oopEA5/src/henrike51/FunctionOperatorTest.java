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
		
		IntIntFunction f2 = new IntIntFunction() {
			@Override
			public int perform(int input) {
				if (input%2==0) {
					return input/2;
				} else {
					return 3*input+1;
				}
			}
		};
		
		IntIntFunction f11 = (input) -> {return input-1;};
		
		IntIntFunction f21 = (input) -> {
			switch (input%2) {
			case 0:
				return input/2;
			case 1:
				return 3*input+1;
			default:
				System.out.println("Wenn Sie diesen Text sehen, wurden die Grundfesten der Mathematik erschütert.");
				return 42;
			}
		};
		
		System.out.println(operator.operate(f1, 10, -10));
		System.out.println(operator.operate(f2, 27, 1));
		System.out.println(operator.operate(f11, 10, -10));
		System.out.println(operator.operate(f21, 27, 1));
		
	}

}
