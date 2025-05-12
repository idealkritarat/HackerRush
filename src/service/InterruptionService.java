package service;

import model.Interruption;

public class InterruptionService {
	public static Interruption generateNewInterruption() {
		return new Interruption("Pig");
	}
}
