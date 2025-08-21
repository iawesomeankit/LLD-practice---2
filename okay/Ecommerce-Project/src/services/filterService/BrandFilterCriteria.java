package services.filterService;

import java.util.List;
import java.util.stream.Collectors;

import models.Product;

public class BrandFilterCriteria implements Criteria{
	private final String brandName;
	
	public BrandFilterCriteria(String brandName){
		this.brandName = brandName;
	}

	@Override
	public List<Product> satisfy(List<Product> products) {
		return products.stream().filter(product -> product.getBrand().getBrandName()==this.brandName).collect(Collectors.toList());
	}
}
