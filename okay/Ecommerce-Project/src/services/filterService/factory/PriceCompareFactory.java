package services.filterService.factory;

import services.filterService.comparisonStrategy.EqualToPrice;
import services.filterService.comparisonStrategy.GreaterThanPrice;
import services.filterService.comparisonStrategy.LessThanPrice;
import services.filterService.comparisonStrategy.PriceComparisonStrategy;

public class PriceCompareFactory {

	public static PriceComparisonStrategy create(String compareType){
		if(compareType=="GreaterThan"){
			return new GreaterThanPrice();
		}
		if(compareType=="LessThan"){
			return new LessThanPrice();
		}
		return new EqualToPrice();
	}
}
