package Model.Parking;

import java.util.List;

import Model.Mobility.vehicleType;

public class ElectricBikeParkingSlot extends ParkingSlot implements BikeSlot, ElectricSlot {

	public ElectricBikeParkingSlot(int slotId, ParkingFloor parkingFloor) {
		super(slotId, parkingFloor, List.of(vehicleType.ELECTRIC_BIKE));
	}

	@Override
	public void chargeVehicle() {
		// Logic to charge the electric bike
		System.out.println("Charging electric bike in slot " + getSlotId());
	}

}
