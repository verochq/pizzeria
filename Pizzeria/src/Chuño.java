public class Chuño extends ToppingDecorator{
	Pizza pizza;

	public Chuño(Pizza pizza) {
		this.pizza = pizza;
	}

	public String getDescription()
	{
		return pizza.getDescription() + ", Chuño";
	}

	public double cost()
	{
		return 1.20 + pizza.cost();
	}

	
}
