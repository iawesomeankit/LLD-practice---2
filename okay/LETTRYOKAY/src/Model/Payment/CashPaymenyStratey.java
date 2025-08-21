package Model.Payment;

public class CashPaymenyStratey implements PaymentStrategy {

	@Override
	public void pay(int amount) {
		// Logic for cash payment processing
		System.out.println("Processing cash payment..."+ " Amount: " + amount + " INR");
		// Here you would typically handle cash transactions, e.g., updating the cash register
		// For demonstration, we just print a message
	}

}
