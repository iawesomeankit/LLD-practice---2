package Model.Pricing;

public interface PricingStrategy {
	/**
	 * Calculates the price based on the given parameters.
	 *
	 * @param basePrice The base price for the service.
	 * @param duration  The duration for which the service is used, in minutes.
	 * @return The calculated price.
	 */
	double calculatePrice(double basePrice, int duration);
}
