package Model.Parking;

import java.util.List;

import Model.Mobility.vehicleType;

public class CarParkingSlot extends ParkingSlot implements CarSlot {

	public CarParkingSlot(int slotId, ParkingFloor parkingFloor) {
		super(slotId, parkingFloor, List.of(vehicleType.CAR, vehicleType.BIKE));
	}

	@Override
	public String toString() {
		return "CarParkingSlot{" +
				"slotId=" + getSlotId() +
				", parkingFloor=" + getParkingFloor() +
				", status=" + getStatus() +
				'}';
	}

}
