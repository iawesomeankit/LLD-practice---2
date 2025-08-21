package services.filterService.comparisonStrategy;

import models.Product;

public class GreaterThanPrice implements PriceComparisonStrategy {

	@Override
	public boolean compare(Product product, double price) {
		return product.getPrice() > price;
	}

}
