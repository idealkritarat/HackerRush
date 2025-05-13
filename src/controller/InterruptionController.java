package controller;

import gui.pane.InterruptionCardPane;
import gui.pane.InterruptionPane;
import io.SoundManager;
import model.Interruption;

public class InterruptionController {

	private static InterruptionPane interruptionPane;
	private static Interruption currentInterruption;

	public static void setup(InterruptionPane interruptionPane) {
		currentInterruption = null;
		InterruptionController.interruptionPane = interruptionPane;
		update();
	}

	private static void update() {
		Thread thread = new Thread(() -> {
			while (!GameController.isGameEnded()) {
				try {
					if (!GameController.isPaused()) {
						if (currentInterruption != null) {
							MissionController.getCurrentMission()
									.setHealth(MissionController.getCurrentMission().getHealth()
											+ MissionController.getCurrentMission().getMaxHealth() * 0.01);
						}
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

	public static void killCurrentInterruption() {
		SoundManager.stopInterruptionSound();
		InterruptionController.setCurrentInterruption(null);
	}

	public static void addInterruption(Interruption interruption) {
		SoundManager.playInterruptionSound();
		setCurrentInterruption(interruption);
		interruptionPane.getChildren().add(new InterruptionCardPane(interruption));
	}

	public static InterruptionPane getInterruptionPane() {
		return interruptionPane;
	}

	public static void setInterruptionPane(InterruptionPane interruptionPane) {
		InterruptionController.interruptionPane = interruptionPane;
	}

	public static Interruption getCurrentInterruption() {
		return currentInterruption;
	}

	public static void setCurrentInterruption(Interruption currentInterruption) {
		InterruptionController.currentInterruption = currentInterruption;
	}

}
