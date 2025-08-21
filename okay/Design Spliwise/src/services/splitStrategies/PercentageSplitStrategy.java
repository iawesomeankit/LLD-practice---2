package services.splitStrategies;

import java.util.ArrayList;
import java.util.List;
import java.util.Map;

import models.Expense;
import models.Split;
import models.User;

public class PercentageSplitStrategy implements SplitStrategy {
    @Override
    public List<Split> calculateSplit(Expense expense, List<User> users, Map<Integer, Integer> paidMap,
            Map<Integer, Integer> percentageMap) {
        if (users == null || users.size() == 0) {
            System.out.println("There are no users to split the bill.");
            return new ArrayList<>();
        }

        int totalAmount = expense.getExpenseAmount();
        List<Split> splits = new ArrayList<>();
        for (User user : users) {
            int percentage = percentageMap != null ? percentageMap.getOrDefault(user.getId(), 0) : 0;
            int userShare = (totalAmount * percentage) / 100;
            int paid = paidMap != null ? paidMap.getOrDefault(user.getId(), 0) : 0;
            splits.add(new Split(expense, user, paid, userShare));
        }

        return splits;
    }
}
