package Model.Payment;

public class UPIPaymentStrategy implements PaymentStrategy {

	@Override
	public void pay(int amount) {
		// Logic for UPI payment processing
		System.out.println("Processing UPI payment..."+ " Amount: " + amount + " INR");
		// Here you would typically integrate with a UPI payment gateway or API
		// For demonstration, we just print a message
	}

}
