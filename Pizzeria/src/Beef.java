public class Beef extends ToppingDecorator{	
	Pizza pizza;

	public Beef(Pizza pizza) {
		this.pizza = pizza;
	}


	public String getDescription()
	{
		return pizza.getDescription() + ", Beef";
	}

	public double cost()
	{
		return 9 + pizza.cost();
	}

	
}
