package model.items;

import controller.ShopController;
import model.Upgrade;

public class IncomeUpgrade extends Upgrade {

	private static final double PRICE_FACTOR = 1.4;
	private static final double MULTIPLIER_FACTOR = 1.15;

	public IncomeUpgrade(String name) {
		super(name);
	}

	@Override
	public double getPrice() {
		return 100 * Math.pow(PRICE_FACTOR, level);
	}

	@Override
	public double getMultiplier() {
		return Math.pow(MULTIPLIER_FACTOR, level);
	}

	@Override
	public double getNextLevelMultiplier() {
		return Math.pow(MULTIPLIER_FACTOR, level + 1);
	}

	@Override
	public void use() {
		ShopController.setIncomeMultiplier(getMultiplier());
	}

}
