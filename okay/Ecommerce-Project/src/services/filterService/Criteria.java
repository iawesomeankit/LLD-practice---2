package services.filterService;

import java.util.List;

import models.Product;

public interface Criteria {
	List<Product> satisfy(List<Product> products);
}
