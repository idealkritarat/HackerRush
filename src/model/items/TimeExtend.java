package model.items;

import controller.GameController;
import controller.MissionController;
import io.SoundManager;
import model.Item;
import model.missions.TimeLimitedMission;

public class TimeExtend extends Item {

	private static final double PRICE_FACTOR = 1.5;
	private static final double TIME_EXTEND_PERCENTAGE = 0.5;

	public TimeExtend(String name) {
		super(name);
	}

	@Override
	public void purchase() {
		if (GameController.getPlayer().getMoney() >= getPrice() && MissionController.getCurrentMission() != null
				&& MissionController.getCurrentMission() instanceof TimeLimitedMission) {
			GameController.getPlayer().purchase(getPrice());
			use();
			SoundManager.playPurchaseSound();
		} else {
			SoundManager.playErrorSound();
		}
	}

	public void use() {
		((TimeLimitedMission) MissionController.getCurrentMission()).extendTime(0.5);
	}

	@Override
	public double getPrice() {
		return 100 * Math.pow(PRICE_FACTOR, GameController.getPlayer().getLevel());
	}

	@Override
	public String getName() {
		if (MissionController.getCurrentMission() instanceof TimeLimitedMission) {
			return name + " ("
					+ String.format("%.2f", ((TimeLimitedMission) MissionController.getCurrentMission()).getTimeLimit()
							* TIME_EXTEND_PERCENTAGE)
					+ " s.)";

		} else {
			return name + " (Can not extend)";
		}
	}

}
