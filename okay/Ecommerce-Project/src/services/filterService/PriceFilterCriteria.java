package services.filterService;

import java.util.List;
import java.util.stream.Collectors;

import models.Product;
import services.filterService.comparisonStrategy.PriceComparisonStrategy;

public class PriceFilterCriteria implements Criteria {

	private final double price;
	private PriceComparisonStrategy priceComparisonStrategy;

	public PriceFilterCriteria(double price,PriceComparisonStrategy priceComparisonStrategy){
		this.price = price;
		this.priceComparisonStrategy = priceComparisonStrategy;
	}

	@Override
	public List<Product> satisfy(List<Product> products) {
		return products.stream().filter( product -> priceComparisonStrategy.compare(product, this.price)).collect(Collectors.toList());
	}
	

}
