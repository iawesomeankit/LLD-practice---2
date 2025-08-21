package services.splitStrategies;

import java.util.ArrayList;
import java.util.List;
import java.util.Map;

import models.Expense;
import models.Split;
import models.*;

public class EqualSplitStrategy implements SplitStrategy{

	@Override
	public List<Split> calculateSplit(Expense expense, List<User> users, Map<Integer, Integer> paidMap,
			Map<Integer, Integer> percentageMap) {
				if(users==null || users.size() ==0){
					System.out.println("There are no users to split the bill.");
					return new ArrayList<>();
				}
				
				int totalAmount = expense.getExpenseAmount();
				int equalAmount = totalAmount/users.size();
				List<Split> splits = new ArrayList<>();
				for(User user:users){
					int paid = paidMap != null ? paidMap.getOrDefault(user.getId(), 0) : 0;
					splits.add(new Split(expense, user, paid, equalAmount));
				}

				return splits;
	}
	
}
