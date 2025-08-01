public class Olives extends ToppingDecorator{
	Pizza pizza;

	public Olives(Pizza pizza) {
		this.pizza = pizza;
	}
	

	public String getDescription()
	{
		return pizza.getDescription() + ", olives";
	}

	public double cost()
	{
		return 1.20 + pizza.cost();
	}

	
}
