public class Choclo extends ToppingDecorator{
	Pizza pizza;

	public Choclo(Pizza pizza) {
		this.pizza = pizza;
	}

	public String getDescription()
	{
		return pizza.getDescription() + ", Choclo";
	}

	public double cost()
	{
		return 5.20 + pizza.cost();
	}

	
}
