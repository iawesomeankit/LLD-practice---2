package services.filterService.comparisonStrategy;

import models.Product;

public interface PriceComparisonStrategy {
	boolean compare(Product product,double price);
}
