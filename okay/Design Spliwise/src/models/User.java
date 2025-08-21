package models;

public class User {
	private int id;
	private String name;
	private String phoneNumber;
	private String password;
	public User(int id,String name, String phoneNumber,String password){
		this.name = name;
		this.phoneNumber = phoneNumber;
		this.password = password;
		this.id=id;
	}
	public int getId() {
		return id;
	}
	public String getName() {
		return name;
	}
	public void setName(String name) {
		this.name = name;
	}
	public String getPhoneNumber() {
		return phoneNumber;
	}
	public void setPhoneNumber(String phoneNumber) {
		this.phoneNumber = phoneNumber;
	}
	public String getPassword() {
		return password;
	}
	public void setPassword(String password) {
		this.password = password;
	}
}
