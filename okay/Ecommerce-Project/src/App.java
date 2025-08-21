import java.util.ArrayList;
import java.util.List;

import models.Brand;
import models.Product;
import services.filterService.AndFilterCriteria;
import services.filterService.BrandFilterCriteria;
import services.filterService.Criteria;
import services.filterService.OrFilterCriteria;
import services.filterService.PriceFilterCriteria;
import services.filterService.comparisonStrategy.PriceComparisonStrategy;
import services.filterService.factory.PriceCompareFactory;

public class App {
    public static void main(String[] args) throws Exception {
        System.out.println("Hello, World!");
		List<Product> products;
		Product p1 = new Product("Redmi Note 10", 1000.00, new Brand("Xiaomi"));
		Product p2 = new Product("iPhone 12", 1200.00, new Brand("Apple"));
		Product p3 = new Product("Galaxy S21", 1100.00, new Brand("Samsung"));
		Product p4 = new Product("Pixel 5", 900.00, new Brand("Google"));
		Product p5 = new Product("OnePlus 8T", 950.00, new Brand("OnePlus"));
		Product p6 = new Product("Redmi Note 12 Pro", 1500.00, new Brand("Xiaomi"));
		products = new ArrayList<>();
		products.add(p1);
		products.add(p2);
		products.add(p3);
		products.add(p4);
		products.add(p5);
		products.add(p6);

		PriceComparisonStrategy greaterThan = PriceCompareFactory.create("GreaterThan");
		PriceComparisonStrategy lessThan = PriceCompareFactory.create("LessThan");
		PriceComparisonStrategy equalTo = PriceCompareFactory.create("EqualTo");


		System.out.println("Products with price greater than 1000:");

		Criteria greaterThanCriteria = new PriceFilterCriteria(900, greaterThan);
		List<Product> filterProducts1 =  greaterThanCriteria.satisfy(products);
		for(Product p :filterProducts1){
			System.out.println(p.getName());
		}

		System.out.println();

		Criteria brandCriteria = new BrandFilterCriteria("Xiaomi");
		List<Product> filterProducts2 =  brandCriteria.satisfy(products);
		for(Product p :filterProducts2){
			System.out.println(p.getName());
		}
		
		System.out.println();
		List<Criteria> alC= new ArrayList<>();
		alC.add(brandCriteria);
		alC.add(greaterThanCriteria);
		Criteria brandAndPriceCriteria = new OrFilterCriteria(alC);

		List<Product> filterProducts3 =  brandAndPriceCriteria.satisfy(products);
		for(Product p :filterProducts3){
			System.out.println(p.getName());
		}


		// for()
		// System.out.println(filteProducts);
		// PriceFilterCriteria lessThanCriteria = new PriceFilterCriteria(1000, lessThan);
		// PriceFilterCriteria equalToCriteria = new PriceFilterCriteria(1000, equalTo);

    }
}
