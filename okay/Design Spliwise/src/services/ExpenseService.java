package services;

import java.util.ArrayList;
import java.util.List;

import models.Expense;
import models.ExpenseGroup;
import models.SplitType;
import models.User;

public class ExpenseService {
	private List<Expense> allExpenses = new ArrayList<>();

	public Expense createExpense(String description, int expenseAmount, SplitType splitType, ExpenseGroup expenseGroup,
								 User createdUser) {
		Expense e = new Expense(description, expenseAmount, splitType, expenseGroup, createdUser);
		allExpenses.add(e);
		return e;
	}

	public void addExpense(Expense e) {
		this.allExpenses.add(e);
	}

	public List<Expense> getAllExpenses() {
		return new ArrayList<>(allExpenses);
	}

	public List<Expense> getExpensesByGroup(ExpenseGroup group) {
		List<Expense> result = new ArrayList<>();
		for (Expense e : allExpenses) {
			if (e.getExpenseGroup() != null && e.getExpenseGroup().equals(group)) {
				result.add(e);
			}
		}
		return result;
	}

	public List<Expense> getExpensesByUser(User user) {
		List<Expense> result = new ArrayList<>();
		for (Expense e : allExpenses) {
			if (e.getCreatedUser() != null && e.getCreatedUser().equals(user)) {
				result.add(e);
			}
		}
		return result;
	}
}
