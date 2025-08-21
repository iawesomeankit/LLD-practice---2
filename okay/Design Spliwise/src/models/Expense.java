package models;

public class Expense {
	private String description;
	private int expenseAmount;
	private SplitType splitType;
	private ExpenseGroup expenseGroup;
	private User createdUser;
	public Expense( String description, int expenseAmount, SplitType splitType, ExpenseGroup expenseGroup,
	User createdUser) {
		this.description = description;
		this.expenseAmount = expenseAmount;
		this.splitType = splitType;
		this.expenseGroup = expenseGroup;
		this.createdUser = createdUser;
	}
	public String getDescription() {
		return description;
	}
	public void setDescription(String description) {
		this.description = description;
	}
	public int getExpenseAmount() {
		return expenseAmount;
	}
	public void setExpenseAmount(int expenseAmount) {
		this.expenseAmount = expenseAmount;
	}
	public SplitType getSplitType() {
		return splitType;
	}
	public void setSplitType(SplitType splitType) {
		this.splitType = splitType;
	}
	public ExpenseGroup getExpenseGroup() {
		return expenseGroup;
	}
	public void setExpenseGroup(ExpenseGroup expenseGroup) {
		this.expenseGroup = expenseGroup;
	}
	public User getCreatedUser() {
		return createdUser;
	}
	public void setCreatedUser(User createdUser) {
		this.createdUser = createdUser;
	}
}
