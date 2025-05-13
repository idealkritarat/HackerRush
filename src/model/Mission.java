package model;

import controller.InterruptionController;
import controller.MissionController;
import controller.ShopController;

//abstract
public abstract class Mission {
	protected String title;
	protected String description;
	protected double maxHealth;
	protected double health;
	protected double moneyReward;
	protected int experienceReward;
	protected boolean isMissionEnded;

	public Mission(String title, String description, double maxHealth, double moneyReward, int experienceReward) {
		super();
		this.title = title;
		this.description = description;
		this.maxHealth = maxHealth;
		this.health = maxHealth;
		this.moneyReward = moneyReward;
		this.experienceReward = experienceReward;
		this.isMissionEnded = false;
	}

	public abstract void start();

	// Hacking
	public void hack(double damage) {
		this.setHealth(health - damage * ShopController.getDamageMultiplier());
	}
	
	// Ending
	public void end() {
		InterruptionController.killCurrentInterruption();
		this.isMissionEnded = true;
	}

	// Health
	public double getMaxHealth() {
		return maxHealth;
	}

	public void setMaxHealth(double maxHealth) {
		this.maxHealth = maxHealth;
	}

	public double getHealth() {
		return health;
	}

	public void setHealth(double health) {
		if (health <= 0)
			MissionController.killMission();

		if (health > maxHealth)
			this.health = maxHealth;
		else
			this.health = health;
	}

	// Rewards
	public double getMoneyReward() {
		return moneyReward;
	}

	public void setMoneyReward(double moneyReward) {
		this.moneyReward = moneyReward;
	}

	public int getExperienceReward() {
		return experienceReward;
	}

	public void setExperienceReward(int experienceReward) {
		this.experienceReward = experienceReward;
	}

	// Title and Description

	public String getTitle() {
		return title;
	}

	public void setTitle(String title) {
		this.title = title;
	}

	public String getDescription() {
		return description;
	}

	public void setDescription(String description) {
		this.description = description;
	}

	public double getHealthPercentage() {
		return this.health / this.maxHealth;
	}

}
