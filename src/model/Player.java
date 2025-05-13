package model;

import Utils.Effects;
import controller.GameController;
import controller.ShopController;

public class Player {
	private final double MAX_EXPERIENCE_FACTOR = 1.5;
	private final double DAMAGE_FACTOR = 1.2;

	private double money;
	private double damage;
	private int experience;
	private int maxExperience;
	private int level;

	public Player() {
		reset();
	}

	// Reset
	public void reset() {
		this.money = 0;
		this.damage = 10;
		this.experience = 0;
		this.maxExperience = 100;
		this.level = 1;
	}

	// Experience
	public void addExperience(int x) {
		if (x < 0)
			return;
		setExperience(getExperience() + x);
		levelUp();
		Effects.shakeAndFlashPercentageBar(GameController.getGamePane().getLevelPane().getExperienceBar());
	}

	private void levelUp() {
		while (getExperience() >= getMaxExperience()) {
			this.setExperience(getExperience() - getMaxExperience());
			this.setMaxExperience((int) (getMaxExperience() * MAX_EXPERIENCE_FACTOR));
			this.setLevel(this.getLevel() + 1);
			this.setDamage(this.getDamage() * DAMAGE_FACTOR);
			GameController.getGamePane().getLevelPane().playLevelUpAnimation();
		}
	}

	// Money
	public void addMoney(double x) {
		setMoney(money + x * ShopController.getIncomeMultiplier());
	}

	public double getMoney() {
		return money;
	}

	public void setMoney(double money) {
		this.money = money;
	}

	public void purchase(double price) {
		this.money -= price;
	}

	// Damage
	public double getDamage() {
		return damage;
	}

	public void setDamage(double damage) {
		this.damage = damage;
	}

	public int getExperience() {
		return experience;
	}

	public void setExperience(int experience) {
		this.experience = experience;
	}

	public int getMaxExperience() {
		return maxExperience;
	}

	public void setMaxExperience(int maxExperience) {
		this.maxExperience = maxExperience;
	}

	public double getExperiencePercentage() {
		return (double) getExperience() / (double) getMaxExperience();
	}

	// Level
	public int getLevel() {
		return level;
	}

	public void setLevel(int level) {
		this.level = level;
	}
}
