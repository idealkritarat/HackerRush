package model.missions;

import controller.GameController;
import controller.InterruptionController;
import javafx.application.Platform;
import model.Mission;
import service.InterruptionService;

public class InterruptedMission extends Mission {

	private double interruptionTime;
	private double nextInterruptionTime;
	
	public InterruptedMission(String title, String description, double maxHealth, double moneyReward,
			int experienceReward, double interruptionTime) {
		super(title, description, maxHealth, moneyReward, experienceReward);
		this.interruptionTime = interruptionTime;
	}

	public void start() {
		Thread thread = new Thread(() -> {
			nextInterruptionTime = interruptionTime;
			while (!GameController.isGameEnded() && !isMissionEnded) {
//				System.out.println(nextInterruptionTime);
				if (GameController.isPaused() || InterruptionController.getCurrentInterruption() != null)
					continue;
				try {
					nextInterruptionTime -= 0.05;
					if(nextInterruptionTime <= 0) {
						Platform.runLater(() ->{							
							InterruptionController.addInterruption(InterruptionService.generateNewInterruption());
						});
						nextInterruptionTime = interruptionTime;
					}
					Thread.sleep(50);
				} catch (InterruptedException e) {
					e.printStackTrace();
				}
			}
		});

		thread.setDaemon(true);
		thread.start();
	}
	

}
