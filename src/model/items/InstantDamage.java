package model.items;

import controller.GameController;
import controller.MissionController;
import io.SoundManager;
import model.Item;

public class InstantDamage extends Item {

	private static final double PRICE_FACTOR = 1.2;
	private static final double INSTANT_DAMAGE_PERCENTAGE = 0.3;

	public InstantDamage(String name) {
		super(name);
	}

	@Override
	public void purchase() {
		if (GameController.getPlayer().getMoney() >= getPrice() && MissionController.getCurrentMission() != null) {
			GameController.getPlayer().purchase(getPrice());
			use();
			SoundManager.playPurchaseSound();
		} else {
			SoundManager.playErrorSound();
		}

	}

	@Override
	public void use() {
		MissionController.getCurrentMission().setHealth(MissionController.getCurrentMission().getHealth()
				- MissionController.getCurrentMission().getMaxHealth() * INSTANT_DAMAGE_PERCENTAGE);
	}

	@Override
	public double getPrice() {
		return 100 * Math.pow(PRICE_FACTOR, GameController.getPlayer().getLevel());
	}

	@Override
	public String getName() {
		if (MissionController.getCurrentMission() == null) {
			return name;
		} else {
			return name + " ("
					+ String.format("%.2f",
							MissionController.getCurrentMission().getMaxHealth() * INSTANT_DAMAGE_PERCENTAGE)
					+ " dmg.)";
		}
	}

}
