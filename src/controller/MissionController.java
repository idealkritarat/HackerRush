package controller;

import java.util.ArrayList;

import Utils.Effects;
import gui.pane.MissionPane;
import io.SoundManager;
import javafx.application.Platform;
import model.Mission;
import service.MissionService;

public class MissionController {

	public static MissionPane missionPane;
	private static Mission currentMission;
	private static ArrayList<Mission> awaitingMissions;
	private static final int MISSION_TIME = 4;
	private static final int AWAITING_MISSION_COUNT_LIMIT = 3;
	private static double nextMissionTime;

	public static void setup(MissionPane missionPane) {
		MissionController.missionPane = missionPane;
		currentMission = null;
		awaitingMissions = new ArrayList<Mission>();
		update();
	}

	// Hacking
	public static void hack() {
		if (currentMission != null) {
			currentMission.hack(GameController.getPlayer().getDamage());
			Effects.shakeAndFlashPercentageBar(GameController.getGamePane().getHackPane().getHealthBar());
			SoundManager.playAttackSound();
		} else {
//			SoundManager.playErrorSound();
		}
	}

	// Mission

	public static void dismissMission() {
		SoundManager.playErrorSound();
		currentMission.end();
		currentMission = null;
	}

	public static void killMission() {
		Effects.shakeAndFlashText(GameController.getGamePane().getHackPane().getGameTitle());
		GameController.getPlayer().addMoney(currentMission.getMoneyReward());
		GameController.getPlayer().addExperience(currentMission.getExperienceReward());
		SoundManager.playMissionSuccessSound();
		currentMission.end();
		currentMission = null;
	}

	public static void acceptMission(Mission mission) {
		currentMission = mission;
		awaitingMissions.remove(mission);
		mission.start();
	}

	public static void rejectMission(Mission mission) {
		awaitingMissions.remove(mission);
	}

	public static Mission getCurrentMission() {
		return currentMission;
	}

	public static void update() {
		Thread thread = new Thread(() -> {
			nextMissionTime = MISSION_TIME;
			while (!GameController.isGameEnded()) {
				try {
					if (!GameController.isPaused()) {
						Platform.runLater(() -> {
							missionPane.getMissionTimeText()
									.setText("NEXT MISSION IN: " + String.format("%.2f", nextMissionTime));
						});
						if (awaitingMissions.size() < AWAITING_MISSION_COUNT_LIMIT && nextMissionTime <= 0) {
							Mission mission = MissionService.generateNewMission();
							Platform.runLater(() -> {
								missionPane.addMission(mission);
							});
							nextMissionTime = MISSION_TIME;
							awaitingMissions.add(mission);
							SoundManager.playNewMissionSound();
						} else {
							nextMissionTime -= 0.05;

						}
						if (nextMissionTime < 0)
							nextMissionTime = 0;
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
