package io;

import java.net.URL;
import java.util.ArrayList;

import javafx.scene.media.AudioClip;
import javafx.scene.media.Media;
import javafx.scene.media.MediaPlayer;

public class SoundManager {
	public static final ArrayList<AudioClip> audioClips = new ArrayList<AudioClip>();

	public static void setGlobalVolume(double volume) {
		double adjustedVolume = Math.min(1.0, Math.max(0.0, volume));
		for (AudioClip audioClip : audioClips) {
			audioClip.setVolume(adjustedVolume);
		}
	}

	// Background music
	private static MediaPlayer backgroundMusicPlayer;

	public static void playBackgroundMusic() {
		// Load background music
		URL musicUrl = SoundManager.class.getResource("/sounds/backgroundMusic.mp3");
		if (musicUrl != null) {
			Media media = new Media(musicUrl.toString());
			backgroundMusicPlayer = new MediaPlayer(media);

			// Set volume
			backgroundMusicPlayer.setVolume(0.3);

			// Set to loop indefinitely
			backgroundMusicPlayer.setCycleCount(MediaPlayer.INDEFINITE);

			// Play the background music
			backgroundMusicPlayer.play();
		} else {
			System.err.println("Background music file not found.");
		}
	}

	// Click sound
	public static final AudioClip CLICK_SOUND = loadAudioClip("/sounds/click.wav");

	public static void playClickSound() {
		if (CLICK_SOUND != null)
			CLICK_SOUND.play();
	}

	// New mission sound
	public static final AudioClip NEW_MISSION_SOUND = loadAudioClip("/sounds/newMission.wav");

	public static void playNewMissionSound() {
		if (NEW_MISSION_SOUND != null)
			NEW_MISSION_SOUND.play();
	}

	// Accept mission sound
	public static final AudioClip ACCEPT_MISSION_SOUND = loadAudioClip("/sounds/acceptMission.wav");

	public static void playAcceptMissionSound() {
		if (ACCEPT_MISSION_SOUND != null)
			ACCEPT_MISSION_SOUND.play();
	}

	// Mission success sound
	public static final AudioClip MISSION_SUCCESS_SOUND = loadAudioClip("/sounds/missionSuccess.wav");

	public static void playMissionSuccessSound() {
		if (MISSION_SUCCESS_SOUND != null)
			MISSION_SUCCESS_SOUND.play();
	}

	// Error sound
	public static final AudioClip ERROR_SOUND = loadAudioClip("/sounds/error.wav");

	public static void playErrorSound() {
		if (ERROR_SOUND != null)
			ERROR_SOUND.play();
	}

	// Attack sound
	public static final AudioClip ATTACK_SOUND = loadAudioClip("/sounds/attack.wav");

	public static void playAttackSound() {
		if (ATTACK_SOUND != null)
			ATTACK_SOUND.play();
	}

	// Button hover sound
	public static final AudioClip BUTTON_HOVER_SOUND = loadAudioClip("/sounds/buttonHover.wav");

	public static void playButtonHoverSound() {
		if (BUTTON_HOVER_SOUND != null)
			BUTTON_HOVER_SOUND.play();
	}

	// Reject mission sound
	public static final AudioClip REJECT_MISSION_SOUND = loadAudioClip("/sounds/rejectMission.wav");

	public static void playRejectMissionSound() {
		if (REJECT_MISSION_SOUND != null)
			REJECT_MISSION_SOUND.play();
	}

	// Interruption sound
	public static final AudioClip INTERRUPTION_SOUND = loadAudioClip("/sounds/interruption.mp3");

	public static void playInterruptionSound() {
		if (INTERRUPTION_SOUND != null)
			INTERRUPTION_SOUND.setCycleCount(AudioClip.INDEFINITE);
		INTERRUPTION_SOUND.play();
	}

	public static void stopInterruptionSound() {
		if (INTERRUPTION_SOUND != null) {
			INTERRUPTION_SOUND.stop();
		}
	}

	// Purchase sound
	public static final AudioClip PURCHASE_SOUND = loadAudioClip("/sounds/purchase.mp3");

	public static void playPurchaseSound() {
		if (PURCHASE_SOUND != null)
			PURCHASE_SOUND.play();
	}

	// Helper method to safely load audio clips
	private static AudioClip loadAudioClip(String path) {
		try {
			URL url = SoundManager.class.getResource(path);

			AudioClip audioClip = url != null ? new AudioClip(url.toString()) : null;

			return audioClip;
		} catch (Exception e) {
			System.err.println("Failed to load sound: " + path + " - " + e.getMessage());
			return null;
		}
	}

}
