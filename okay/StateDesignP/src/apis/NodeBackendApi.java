package apis;

public class NodeBackendApi implements APIBackendApi {

	public int createTransaction(String atmId) {
		// Simulate API call to create a transaction
		if(atmId == null || atmId.isEmpty()) {
			throw new IllegalArgumentException("ATM ID cannot be null or empty");
		}
		System.out.println("Creating transaction for ATM: " + atmId);
		return (int) (Math.random() * 10000); // Simulate a transaction ID
	}
}
