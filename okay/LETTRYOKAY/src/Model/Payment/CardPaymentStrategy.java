package Model.Payment;

public class CardPaymentStrategy implements PaymentStrategy {

	@Override
	public void pay(int amount) {
		// Logic for card payment processing
		System.out.println("Processing card payment..."+ " Amount: " + amount + " INR");
		// Here you would typically integrate with a payment gateway or API
		// For demonstration, we just print a message
	}


}
