package Model.Mobility;

public class ElectricBike extends Vehicle implements ElectricVehicle {

	private double currentCharge; // in kWh

	public ElectricBike(String registrationNumber, String color, double initialCharge) {
		super(registrationNumber, color, vehicleType.ELECTRIC_BIKE);
		this.currentCharge = initialCharge;
	}

	@Override
	public double getCurrentCharge() {
		return currentCharge;
	}

	@Override
	public void charge() {
		// Logic to charge the bike, e.g., increase currentCharge
		currentCharge += 1.0; // Example: charging by 1 kWh
		System.out.println("Charging the electric bike... Current charge: " + currentCharge + " kWh");
	}

}
