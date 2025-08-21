package Model.Ticket;

import java.util.List;
import java.util.Optional;

import Model.Mobility.Vehicle;
// import Model.Mobility.vehicleType;
import Model.Parking.ParkingSlot;
import Model.Payment.PaymentStrategy;
import Model.Pricing.PricingStrategy;

public class Ticket {
	private final int ticketId;
	private Integer entryTime;
	private Optional<Integer> exitTime;
	private Vehicle vehicle;
	private ParkingSlot parkingSlot;
	private List<PricingStrategy> pricingStrategies;
	private Optional<PaymentStrategy> paymentStrategy;
	public Ticket(int ticketId, Integer entryTime, Vehicle vehicle, ParkingSlot parkingSlot,
			List<PricingStrategy> pricingStrategies) {
		this.ticketId = ticketId;
		this.entryTime = entryTime;
		this.exitTime = Optional.empty();
		this.vehicle = vehicle;
		this.parkingSlot = parkingSlot;
		this.pricingStrategies = pricingStrategies;
	}

	public int getTicketId() {
		return ticketId;
	}

	public Integer getEntryTime() {
		return entryTime;
	}

	public Optional<Integer> getExitTime() {
		return exitTime;
	}

	public Vehicle getVehicle() {
		return vehicle;
	}

	public ParkingSlot getParkingSlot() {
		return parkingSlot;
	}

	public List<PricingStrategy> getPricingStrategies() {
		return pricingStrategies;
	}

	public void setExitTime(Integer exitTime) {
		this.exitTime = Optional.ofNullable(exitTime);
	}

	public Optional<PaymentStrategy> getPaymentStrategy() {
		return paymentStrategy;
	}

	public void setPaymentStrategy(Optional<PaymentStrategy> paymentStrategy) {
		this.paymentStrategy = paymentStrategy;
	}

	public void calculateAndPay(){
		if (exitTime.isEmpty()) {
			throw new IllegalStateException("Exit time must be set before calculating price.");
		}
		int duration = exitTime.get() - entryTime;
		int totalPrice = 0;
		for (PricingStrategy strategy : pricingStrategies) {
			totalPrice += strategy.calculatePrice(100,duration);
		}
		if (paymentStrategy.isPresent()) {
			paymentStrategy.get().pay(totalPrice);
			System.out.println("Total price: " + totalPrice);
		} else {
			System.out.println("No payment strategy set.");
		}
	}
}
