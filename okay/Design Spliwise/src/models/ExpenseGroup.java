package models;

import java.util.List;

public class ExpenseGroup {
	private String groupName;
	private User owner;
	private List<User> members;
	public ExpenseGroup(String groupName, User owner, List<User> members) {
		this.groupName = groupName;
		this.owner = owner;
		this.members = members;
	} 
	public String getGroupName() {
		return groupName;
	}
	public void setGroupName(String groupName) {
		this.groupName = groupName;
	}
	public User getOwner() {
		return owner;
	}
	public void setOwner(User owner) {
		this.owner = owner;
	}
	public List<User> getMembers() {
		return members;
	}
	public void setMembers(List<User> members) {
		this.members = members;
	}

	public void addMembers(User user) {
		this.members.add(user);
	}

	public void removeMembers(User user) {
		this.members.remove(user);
	}


	
}
