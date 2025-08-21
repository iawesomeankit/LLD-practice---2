package Model.Service;

import java.util.HashMap;
// import java.util.List;

import Model.Mobility.Vehicle;
import Model.Parking.FindSlotStrategy;
import Model.Parking.LinearSearchStartegy;
// import Model.Parking.ParkingFloor;
import Model.Parking.ParkingLot;
import Model.Parking.ParkingSlot;

public class ParkingLotService {
	
	static ParkingLot parkingLot;
	static HashMap <String, ParkingSlot> parkingSlotsMap = new HashMap<>();

 
	public ParkingLotService(ParkingLot parkingLot) {
		ParkingLotService.parkingLot = parkingLot;
	}

	public static void parkVehicle(Vehicle vehicle) {
		// Logic to park the vehicle in the parking lot
		// This could involve finding a slot, updating the status, etc.
		FindSlotStrategy findSlotStrategy = new LinearSearchStartegy();
		ParkingSlot slot = findSlotStrategy.findSlot(parkingLot, vehicle);
		System.out.println("Parking vehicle: " + vehicle.getRegistrationNumber());
		System.out.println("Found slot: " + slot.getSlotId() + " on floor: " + slot.getParkingFloor().getFloorNumber());
		parkingSlotsMap.put(vehicle.getRegistrationNumber(), slot);
	}
}
