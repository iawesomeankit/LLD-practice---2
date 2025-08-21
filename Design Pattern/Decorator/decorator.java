package Decorator;

// Component Interface
interface Coffee {
    String getDescription();
    double getCost();
}

// Concrete Component
class BasicCoffee implements Coffee {
    @Override
    public String getDescription() {
        return "Basic Coffee";
    }

    @Override
    public double getCost() {
        return 2.0; // Base cost
    }
}

// Decorator Abstract Class
abstract class CoffeeDecorator implements Coffee {

}

// Concrete Decorators
class MilkDecorator extends CoffeeDecorator {
    Coffee coffee;
    public MilkDecorator(Coffee coffee) {
//        super(coffee);
        this.coffee = coffee;
    }

    @Override
    public String getDescription() {
        return coffee.getDescription() + ", Milk";
    }

    @Override
    public double getCost() {
        return coffee.getCost() + 0.5; // Add cost of milk
    }
}

class SugarDecorator extends CoffeeDecorator {
    Coffee coffee;
    public SugarDecorator(Coffee coffee) {
//        super(coffee);
        this.coffee = coffee;
    }

    @Override
    public String getDescription() {
        return coffee.getDescription() + ", Sugar";
    }

    @Override
    public double getCost() {
        return coffee.getCost() + 0.2; // Add cost of sugar
    }
}

class WhippedCreamDecorator extends CoffeeDecorator {
    Coffee coffee;
    public WhippedCreamDecorator(Coffee coffee) {
//        super(coffee);
        this.coffee = coffee;
    }

    @Override
    public String getDescription() {
        return coffee.getDescription() + ", Whipped Cream";
    }

    @Override
    public double getCost() {
        return coffee.getCost() + 0.7; // Add cost of whipped cream
    }
}

// Client Code
public class decorator {
    public static void main(String[] args) {
        // Basic coffee
        Coffee basicCoffee = new BasicCoffee();
        System.out.println(basicCoffee.getDescription() + " = $" + basicCoffee.getCost());

        // Coffee with milk
        Coffee milkCoffee = new MilkDecorator(basicCoffee);
        System.out.println(milkCoffee.getDescription() + " = $" + milkCoffee.getCost());

        // Coffee with milk and sugar
        Coffee milkAndSugarCoffee = new SugarDecorator(milkCoffee);
        System.out.println(milkAndSugarCoffee.getDescription() + " = $" + milkAndSugarCoffee.getCost());

        // Coffee with milk, sugar, and whipped cream
        Coffee deluxeCoffee = new WhippedCreamDecorator(milkAndSugarCoffee);
        System.out.println(deluxeCoffee.getDescription() + " = $" + deluxeCoffee.getCost());
    }
}
