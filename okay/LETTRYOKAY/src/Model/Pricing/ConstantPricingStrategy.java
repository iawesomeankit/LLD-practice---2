package Model.Pricing;

public class ConstantPricingStrategy implements PricingStrategy {

	@Override
	public double calculatePrice(double rate, int duration) {
		return 1000.00; // Returns a constant price of 1000.00 INR regardless of rate or duration
	}

}
