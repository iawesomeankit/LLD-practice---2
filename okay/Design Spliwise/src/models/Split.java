package models;

public class Split {
	private Expense expense;
	private User user;
	private int pay;
	private int owe;
	public Split(Expense expense, User user, int pay, int owe) {
		this.expense = expense;
		this.user = user;
		this.pay = pay;
		this.owe = owe;
	}
	public Expense getExpense() {
		return expense;
	}
	public void setExpense(Expense expense) {
		this.expense = expense;
	}
	public User getUser() {
		return user;
	}
	public void setUser(User user) {
		this.user = user;
	}
	public int getPay() {
		return pay;
	}
	public void setPay(int pay) {
		this.pay = pay;
	}
	public int getOwe() {
		return owe;
	}
	public void setOwe(int owe) {
		this.owe = owe;
	}

}
