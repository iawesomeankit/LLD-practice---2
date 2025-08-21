package Model.Mobility;

public abstract class Vehicle {
	private String registrationNumber;
	private String color;
	private vehicleType type;

	public Vehicle(String registrationNumber, String color, vehicleType type) {
		this.registrationNumber = registrationNumber;
		this.color = color;
		this.type = type;
	}

	public String getRegistrationNumber() {
		return registrationNumber;
	}

	public String getColor() {
		return color;
	}

	public vehicleType getType() {
		return type;
	}

	public void setRegistrationNumber(String registrationNumber) {
		this.registrationNumber = registrationNumber;
	}

	public void setColor(String color) {
		this.color = color;
	}

	public void setType(vehicleType type) {
		this.type = type;
	}
}
