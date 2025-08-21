package Model.Parking;

import Model.Mobility.Vehicle;

public interface FindSlotStrategy  {
	ParkingSlot findSlot(ParkingLot parkingLot, Vehicle vehicle);
}
