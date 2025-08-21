package Model.Mobility;

public class ElectricCar extends Vehicle implements ElectricVehicle {

	private double currentCharge; // in kWh
	public ElectricCar(String registrationNumber,String color,double currentCharge) {
		super(registrationNumber, color, vehicleType.ELECTRIC_CAR);
		this.currentCharge = currentCharge; // Initialize with no charge
	}

	@Override
	public double getCurrentCharge(){
		return this.currentCharge;
	}

	@Override
	public void charge(){
		currentCharge += 1.0; // Example: charging by 1 kWh
		System.out.println("Charging the electric car...");
	}
}
