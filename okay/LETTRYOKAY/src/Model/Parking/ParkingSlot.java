package Model.Parking;
import java.util.List;
import java.util.Optional;

import Model.Mobility.Vehicle;
import Model.Mobility.vehicleType;

public abstract class ParkingSlot {
	private final List<vehicleType> supportedVehicleTypes;
	private final int slotId;
	private ParkingStatus status;
	private ParkingFloor parkingFloor;
	private Optional<Vehicle> vehicle; 

	public ParkingSlot(int slotId, ParkingFloor parkingFloor, List<vehicleType> supportedVehicleTypes) {
		this.slotId = slotId;
		this.parkingFloor = parkingFloor;
		this.supportedVehicleTypes = supportedVehicleTypes;
		this.status = ParkingStatus.AVAILABLE; // Default status
		this.parkingFloor.addParkingSlot(this);
	}

	public int getSlotId() {
		return slotId;
	}
	

	public ParkingFloor getParkingFloor() {
		return parkingFloor;
	}

	public void setParkingFloor(ParkingFloor parkingFloor) {
		this.parkingFloor = parkingFloor;
	}

	public List<vehicleType> getSupportedVehicleTypes() {
		return supportedVehicleTypes;
	}

	public ParkingStatus getStatus() {
		return status;
	}

	public void setStatus(ParkingStatus status) {
		this.status = status;
	}

	public Optional<Vehicle> getVehicle() {
		return vehicle;
	}

	public void setVehicle(Optional<Vehicle> vehicle) {
		// this.vehicle = vehicle;
		// if (vehicle.isPresent()) {
		// 	this.status = ParkingStatus.OCCUPIED;
		// } else {
		// 	this.status = ParkingStatus.AVAILABLE;
		// }
		boolean isVehicleTypeSupported = supportedVehicleTypes.contains(vehicle.get().getType());
		if (isVehicleTypeSupported) {
			this.vehicle = vehicle;
			this.status = ParkingStatus.OCCUPIED;
		} else {
			System.out.println("Vehicle type " + vehicle.get().getType() + " is not supported by this parking slot.");
			throw new IllegalArgumentException("Vehicle type not supported by this parking slot.");
		}
	}

	public void removeVehicle() {
		this.vehicle = Optional.empty();
		this.status = ParkingStatus.AVAILABLE;
	}
}
