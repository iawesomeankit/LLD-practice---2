package services;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

import models.Expense;
import models.ExpenseGroup;
import models.Split;
import models.User;

public class SettleUpService {
    // Settle up for a specific user across all expenses
    public Map<User, Integer> settleByUser(User user, List<Expense> expenses, List<Split> splits) {
        Map<User, Integer> balanceMap = new HashMap<>();
        for (Split split : splits) {
            User u = split.getUser();
            int paid = split.getPay();
            int owed = split.getOwe();
            balanceMap.put(u, balanceMap.getOrDefault(u, 0) + (paid - owed));
        }
        return balanceMap;
    }

    // Settle up for a group
    public Map<User, Integer> settleGroup(ExpenseGroup group, List<Expense> expenses, List<Split> splits) {
        Map<User, Integer> balanceMap = new HashMap<>();
        for (Split split : splits) {
            User u = split.getUser();
            int paid = split.getPay();
            int owed = split.getOwe();
            balanceMap.put(u, balanceMap.getOrDefault(u, 0) + (paid - owed));
        }
        return balanceMap;
    }

    // Get net balances for all users in a group
    public Map<User, Integer> getNetBalances(List<Split> splits) {
        Map<User, Integer> netBalances = new HashMap<>();
        for (Split split : splits) {
            User user = split.getUser();
            int paid = split.getPay();
            int owed = split.getOwe();
            netBalances.put(user, netBalances.getOrDefault(user, 0) + (paid - owed));
        }
        return netBalances;
    }

    // Utility: Get all splits for a group
    public void printBalances(Map<User, Integer> balances) {
        for (Map.Entry<User, Integer> entry : balances.entrySet()) {
            System.out.println(entry.getKey().getName() + " balance: " + entry.getValue());
        }
    }
}
