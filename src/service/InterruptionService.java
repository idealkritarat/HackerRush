package service;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.Random;

import model.Interruption;

public class InterruptionService {

	public static Interruption generateNewInterruption() {
		return new Interruption(getRandomWord());
	}

	public static final ArrayList<String> EASY_WORDS = new ArrayList<>(
			Arrays.asList("HACK", "ROOT", "ADMIN", "CODE", "BYTE", "FILE", "PASS", "NODE", "DATA", "SUDO"));

	public static final ArrayList<String> MEDIUM_WORDS = new ArrayList<>(
			Arrays.asList("BREACH", "CRYPTO", "PROXY", "PACKET", "SHELL"));

	public static final ArrayList<String> HARD_WORDS = new ArrayList<>(
			Arrays.asList("BOTNET", "SCANNER", "SNIFFER", "EXPLOIT"));

	public static final ArrayList<String> EXPERT_WORDS = new ArrayList<>(Arrays.asList("AUTHOR", "PENETR"));

	public static String getRandomWord() {
		Random random = new Random();
		int roll = random.nextInt(100); // 0–99

		if (roll < 50) { // 50% chance
			return EASY_WORDS.get(random.nextInt(EASY_WORDS.size()));
		} else if (roll < 80) { // 30% chance
			return MEDIUM_WORDS.get(random.nextInt(MEDIUM_WORDS.size()));
		} else if (roll < 95) { // 15% chance
			return HARD_WORDS.get(random.nextInt(HARD_WORDS.size()));
		} else { // 5% chance
			return EXPERT_WORDS.get(random.nextInt(EXPERT_WORDS.size()));
		}
	}

}
