package model;

public abstract class Item implements Purchasable{
	
	protected String name;
	
	public Item(String name) {
		this.name = name;
	}
	

	public void setName(String name) {
		this.name = name;
	}
	
	public abstract String getName();
	public abstract double getPrice();
	public abstract void use();
	
}
