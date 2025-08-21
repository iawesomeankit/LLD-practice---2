package services.splitStrategies;

import java.util.List;
import java.util.Map;

import models.Expense;
import models.Split;
import models.*;

public interface SplitStrategy {
	List<Split> calculateSplit(Expense expense, List<User> users, Map<Integer, Integer> paidMap, Map<Integer, Integer> percentageMap);
}
