package service;

import java.util.Random;
import java.util.concurrent.ThreadLocalRandom;

import controller.GameController;
import model.Mission;
import model.missions.InterruptedMission;
import model.missions.SimpleMission;
import model.missions.TimeLimitedMission;

public class MissionService {
	private static final double BASE_TIME = 5.0;
	private static final double TIME_VARIATION = 2.0;

	private static final double BASE_INTERRUPTION_TIME = 6.0;
	private static final double INTERRUPTION_TIME_VARIATION = 2.0;

	private static final double REWARD_FACTOR = 50.0;

	private static final Random rand = new Random();

	public static Mission generateNewMission() {

		double tMin = Math.max(1.0, BASE_TIME);
		double tMax = tMin + TIME_VARIATION;
		double timeLimit = ThreadLocalRandom.current().nextDouble(tMin, tMax);

		double itMin = Math.max(1.0, BASE_INTERRUPTION_TIME);
		double itMax = itMin + INTERRUPTION_TIME_VARIATION;
		double interruptionTime = ThreadLocalRandom.current().nextDouble(itMin, itMax);

		double maxHealth = 50 * Math.pow(1.4, GameController.getPlayer().getLevel());
		double totalReward = GameController.getPlayer().getLevel() * REWARD_FACTOR;
		double moneyReward = Math.ceil(totalReward * (tMax - timeLimit) / (tMax - tMin));
		int expReward = (int) (Math.ceil(totalReward) - moneyReward);
		int choice = rand.nextInt(3);
//		return generateInterruptedMission(maxHealth, moneyReward, expReward, interruptionTime);
		if (choice == 0) {
			return generateSimpleMission(maxHealth, moneyReward, expReward);
		} else if (choice == 1) {
			return generateInterruptedMission(maxHealth, moneyReward, expReward, interruptionTime);
		} else {
			return generateTimeLimitedMission(maxHealth, moneyReward, expReward, timeLimit);
		}
	}

	private static Mission generateSimpleMission(double maxHealth, double moneyReward, int expReward) {
		String[] descriptions = { "Infiltrate an old university database with weak credentials.",
				"Bypass a firewall on a small business server — low risk.",
				"Hack into a forgotten cloud bucket. No one is watching.",
				"Exploit a known vulnerability in an open FTP server.",
				"Scan and access a device on a public network with default credentials." };
		String description = descriptions[rand.nextInt(descriptions.length)];
		return new SimpleMission("Routine Breach", description, maxHealth, moneyReward, expReward);
	}

	private static Mission generateInterruptedMission(double maxHealth, double moneyReward, int expReward,
			double interruptionTime) {
		String[] descriptions = { "Hack through a mobile network with frequent packet loss.",
				"You're piggybacking on a satellite relay — expect signal drops.",
				"Route through unstable proxies. Keep reconnecting if needed.",
				"Penetrate a corporate server during backup hours — unstable uptime.",
				"Access a device behind a load balancer that's constantly shifting." };
		String description = descriptions[rand.nextInt(descriptions.length)];
		return new InterruptedMission("Network Disruption", description, maxHealth, moneyReward, expReward,
				interruptionTime);
	}

	private static Mission generateTimeLimitedMission(double maxHealth, double moneyReward, int expReward,
			double timeLimit) {
		String title = "Timed Extraction";
		String[] descriptions = { "You have 90 seconds before the IDS triggers a lockdown.",
				"Extract classified files before the VPN resets the session.",
				"Grab the payload and disconnect before the admin logs in.",
				"The target system is only online briefly — act fast.",
				"Get in and out while the honeypot timer is still counting down." };
		String description = descriptions[rand.nextInt(descriptions.length)];
		return new TimeLimitedMission("Timed Extraction", description, maxHealth, moneyReward, expReward, timeLimit);
	}
}
