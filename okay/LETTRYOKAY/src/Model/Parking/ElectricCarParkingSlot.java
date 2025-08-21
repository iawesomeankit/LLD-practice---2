package Model.Parking;

import java.util.List;

import Model.Mobility.vehicleType;

public class ElectricCarParkingSlot extends ParkingSlot implements ElectricSlot, CarSlot {

	public ElectricCarParkingSlot(int slotId, ParkingFloor parkingFloor) {
		super(slotId, parkingFloor, List.of(vehicleType.ELECTRIC_CAR,vehicleType.ELECTRIC_BIKE));
	}

	@Override
	public void chargeVehicle() {
		// Logic to charge the electric vehicle
		System.out.println("Charging electric vehicle in slot ");
	}

}
