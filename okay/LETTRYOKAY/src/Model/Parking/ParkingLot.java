package Model.Parking;

import java.util.List;

import Model.Service.ParkingLotService;

public class ParkingLot {
	private List<ParkingFloor> parkingFloors;
	ParkingLotService parkingLotService;
	public ParkingLot(List<ParkingFloor> parkingFloors) {
		this.parkingFloors = parkingFloors;
		this.parkingLotService = new ParkingLotService(this);
	}

	public List<ParkingFloor> getParkingFloors() {
		return parkingFloors;
	}

	public void addParkingFloor(ParkingFloor parkingFloor) {
		this.parkingFloors.add(parkingFloor);
	}

	public ParkingFloor getParkingFloor(int floorNumber) {
		for (ParkingFloor floor : parkingFloors) {
			if (floor.getFloorNumber() == floorNumber) {
				return floor;
			}
		}
		return null; // or throw an exception if preferred
	}

	public void removeParkingFloor(int floorNumber) {
		ParkingFloor floorToRemove = getParkingFloor(floorNumber);
		if (floorToRemove != null) {
			parkingFloors.remove(floorToRemove);
		} else {
			System.out.println("Parking floor not found: " + floorNumber);
		}
	}

}
