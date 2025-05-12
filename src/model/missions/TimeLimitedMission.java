package model.missions;

import controller.GameController;
import controller.MissionController;
import model.Mission;

public class TimeLimitedMission extends Mission {
	
	private double timeLimit;
	private double timeLeft;

	public TimeLimitedMission(String title, String description, double maxHealth, double moneyReward,
			int experienceReward, double timeLimit) {
		super(title, description, maxHealth, moneyReward, experienceReward);
		this.timeLimit = timeLimit;
	}

	public void start() {
		Thread thread = new Thread(() -> {
			timeLeft = timeLimit;
			while (!GameController.isGameEnded() && !isMissionEnded) {
				if (GameController.isPaused())
					continue;
				try {
					timeLeft -= 0.05;
					if(timeLeft <= 0) {
						MissionController.dismissMission();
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
	

	public double getTimeLeft() {
		return timeLeft;
	}
	
	public void extendTime(double percentage) {
		timeLeft += percentage * timeLimit;
	}

	public double getTimeLimit() {
		return timeLimit;
	}

	public void setTimeLimit(double timeLimit) {
		this.timeLimit = timeLimit;
	}
	
	

}
