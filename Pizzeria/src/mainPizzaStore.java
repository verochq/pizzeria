public class mainPizzaStore { 
	public static void main(String args[]) {
		
		Pizza pizza = new ThincrustPizza();
		Pizza cheesePizza = new Cheese(pizza);
		Pizza greekPizza = new Olives(cheesePizza);

		System.out.println(greekPizza.getDescription() + " $" + greekPizza.cost());

		//Pizza Illimani
		Pizza illimaniPizza = new Beef(cheesePizza);
		illimaniPizza = new Choclo(illimaniPizza);
		illimaniPizza = new Chuño(illimaniPizza);

		System.out.println(illimaniPizza.getDescription() + " $"+ illimaniPizza.cost());
			
	}

}
