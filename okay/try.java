class Try {
	public static void main(String[] args) {
		try {
			// Simulate some code that might throw an exception
			int result = 10 / 2; // This will throw ArithmeticException
			System.out.println("Result: " + result);
		} catch (ArithmeticException e) {
			System.out.println("Caught an arithmetic exception: " + e.getMessage());
		} catch (Exception e) {
			System.out.println("Caught a general exception: " + e.getMessage());
		} finally {
			System.out.println("This block always executes.");
		}
	}
}