public class Cheese extends ToppingDecorator{
	Pizza pizza;

	public Cheese(Pizza pizza) {
		this.pizza = pizza;
	}


	public String getDescription()
	{
		return pizza.getDescription() + ", cheese";
	}

	public double cost()
	{
		return 2.20 + pizza.cost();
	}

	
}
