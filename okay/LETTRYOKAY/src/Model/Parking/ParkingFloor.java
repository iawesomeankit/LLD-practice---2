package Model.Parking;

import java.util.List;

public class ParkingFloor {
	private int floorNumber;
	private List<ParkingSlot> parkingSlots;

	public ParkingFloor(int floorNumber, List<ParkingSlot> parkingSlots) {
		this.floorNumber = floorNumber;
		this.parkingSlots = parkingSlots;
	}

	public int getFloorNumber() {
		return floorNumber;
	}

	public void setFloorNumber(int floorNumber) {
		this.floorNumber = floorNumber;
	}

	public List<ParkingSlot> getParkingSlots() {
		return parkingSlots;
	}

	public void addParkingSlot(ParkingSlot slot) {
		this.parkingSlots.add(slot);
	}
}
