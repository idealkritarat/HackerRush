package model;

import controller.GameController;
import io.SoundManager;

public abstract class Upgrade extends Item{
	
	protected int level;
	
	public Upgrade(String name) {
		super(name);
	}
	
	public int getLevel() {
		return level;
	}

	public void setLevel(int level) {
		this.level = level;
	}
	
	public abstract double getMultiplier();
	public abstract double getNextLevelMultiplier();

	@Override
	public void purchase() {
		if(GameController.getPlayer().getMoney() >= getPrice()) {	
			GameController.getPlayer().purchase(getPrice());
			level++;
			use();
			SoundManager.playPurchaseSound();
		} else {
			SoundManager.playErrorSound();
		}
	}
	
	@Override
	public String getName() {
		return name;
	}


}
