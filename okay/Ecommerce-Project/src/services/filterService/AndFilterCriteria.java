package services.filterService;

import java.util.List;
import java.util.stream.Collectors;

import models.Product;

public class AndFilterCriteria implements Criteria {

	List<Criteria> allCriteria;
	public AndFilterCriteria(List<Criteria> allCriteria){
		this.allCriteria = allCriteria;
	}

	@Override
	public List<Product> satisfy(List<Product> products) {
		return products.stream().filter(product -> allCriteria.stream()
				.allMatch(criteria -> criteria.satisfy(List.of(product)).contains(product)))
				.collect(Collectors.toList());
	}
	
}
