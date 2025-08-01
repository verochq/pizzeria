public abstract class Pizza {
	protected String description = "Basic Pizza";
  
	public String getDescription() {
		return description;
	}

	public void setDescription(String description)
	{
		this.description = description;
	}
 
	public abstract double cost();

}
