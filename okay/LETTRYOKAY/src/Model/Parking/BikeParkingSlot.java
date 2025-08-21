package Model.Parking;

import java.util.List;

import Model.Mobility.vehicleType;

public class BikeParkingSlot extends ParkingSlot implements BikeSlot {

	public BikeParkingSlot(int slotId, ParkingFloor parkingFloor) {
		super(slotId, parkingFloor, List.of(vehicleType.BIKE));
	}

	@Override
	public String toString() {
		return "BikeParkingSlot{" +
				"slotId=" + getSlotId() +
				", status=" + getStatus() +
				", parkingFloor=" + getParkingFloor() +
				'}';
	}

	

}
