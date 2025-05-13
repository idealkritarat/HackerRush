package model.missions;

import controller.GameController;
import controller.MissionController;
import model.Mission;

public class SimpleMission extends Mission {

	public SimpleMission(String title, String description, double maxHealth, double moneyReward, int experienceReward) {
		super(title, description, maxHealth, moneyReward, experienceReward);
	}

	@Override
	public void start() {
		Thread thread = new Thread(() -> {
			while (!GameController.isGameEnded() && !isMissionEnded) {
				
				try {
					if (!GameController.isPaused() && MissionController.getCurrentMission() != null) {
						MissionController.getCurrentMission()
								.setHealth(MissionController.getCurrentMission().getHealth()
										+ MissionController.getCurrentMission().getMaxHealth() * 0.01);
					}
					Thread.sleep(200);
				} catch (InterruptedException e) {
					e.printStackTrace();
				}
			}
		});

		thread.setDaemon(true);
		thread.start();
	}

}
