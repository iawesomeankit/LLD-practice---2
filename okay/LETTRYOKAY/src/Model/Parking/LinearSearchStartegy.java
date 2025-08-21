package Model.Parking;

import Model.Mobility.Vehicle;

public class LinearSearchStartegy implements FindSlotStrategy {

	@Override
	public ParkingSlot findSlot(ParkingLot parkingLot, Vehicle vehicle) {
		// Iterate through all parking slots in the parking lot
		for (ParkingFloor floor : parkingLot.getParkingFloors()) {
			for (ParkingSlot slot : floor.getParkingSlots()) {
				// Check if the slot is available and can accommodate the vehicle
				if (slot.getStatus() == ParkingStatus.AVAILABLE && slot.getSupportedVehicleTypes().contains(vehicle.getType())) {
					// slot.setVehicle(vehicle); // Set the vehicle in the slot
					return slot; // Return the first available slot found
				}
			}
		}
		return null; // No available slot found
	}

}
