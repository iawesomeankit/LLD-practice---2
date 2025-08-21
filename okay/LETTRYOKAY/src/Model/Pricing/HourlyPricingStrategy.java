package Model.Pricing;

public class HourlyPricingStrategy implements PricingStrategy {

	@Override
	public double calculatePrice(double hourlyRate, int duration) {
		// Calculate the price based on the hourly rate and duration in minutes
		return (duration / 60.0) * hourlyRate;
	}

}
