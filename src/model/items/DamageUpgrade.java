package model.items;

import controller.ShopController;
import model.Upgrade;

public class DamageUpgrade extends Upgrade {

	public DamageUpgrade(String name) {
		super(name);
	}

	@Override
	public double getPrice() {
		return 100 * Math.pow(1.4, level);
	}

	@Override
	public double getMultiplier() {
		return Math.pow(1.15, level);
	}

	@Override
	public double getNextLevelMultiplier() {
		return Math.pow(1.15, level + 1);
	}

	@Override
	public void use() {
		ShopController.setDamageMultiplier(getMultiplier());
	}


}
