package io;

import java.net.URL;
import java.util.ArrayList;
import javafx.scene.media.Media;
import javafx.scene.media.MediaPlayer;

public class SoundManager {
	private static double soundEffectVolume = 1;
	private static double backgroundMusicVolume = 1;
	private static double masterVolume = 1;

	private static final ArrayList<MediaPlayer> soundEffects = new ArrayList<>();

	public static void updateVolume() {
		for (MediaPlayer soundEffect : soundEffects) {
			soundEffect.setVolume(soundEffectVolume * masterVolume);
		}
		if (backgroundMusicPlayer != null) {
			backgroundMusicPlayer.setVolume(backgroundMusicVolume * masterVolume);
		}
	}

	public static void setMasterVolume(double volume) {
		masterVolume = Math.min(1.0, Math.max(0.0, volume));
		updateVolume();
	}

	public static void setSoundEffectsVolume(double volume) {
		soundEffectVolume = Math.min(1.0, Math.max(0.0, volume));
		updateVolume();
	}

	public static void setBackgroundMusicVolume(double volume) {
		backgroundMusicVolume = Math.min(1.0, Math.max(0.0, volume));
		updateVolume();
	}

	// Background music
	private static MediaPlayer backgroundMusicPlayer;

	public static void playBackgroundMusic() {
		URL musicUrl = SoundManager.class.getResource("/sounds/backgroundMusic.mp3");
		if (musicUrl != null) {
			Media media = new Media(musicUrl.toString());
			backgroundMusicPlayer = new MediaPlayer(media);
			backgroundMusicPlayer.setCycleCount(MediaPlayer.INDEFINITE);
			backgroundMusicPlayer.setVolume(backgroundMusicVolume * masterVolume);
			backgroundMusicPlayer.play();
		} else {
			System.err.println("Background music file not found.");
		}
	}

	private static MediaPlayer loadMediaPlayer(String path) {
		try {
			URL url = SoundManager.class.getResource(path);
			if (url != null) {
				MediaPlayer player = new MediaPlayer(new Media(url.toString()));
				player.setVolume(soundEffectVolume * masterVolume);
				soundEffects.add(player);
				return player;
			} else {
				System.err.println("Sound file not found: " + path);
				return null;
			}
		} catch (Exception e) {
			System.err.println("Failed to load sound: " + path + " - " + e.getMessage());
			return null;
		}
	}

	private static void play(MediaPlayer player) {
		if (player != null) {
			player.stop();
			player.play();
		}
	}

	public static final MediaPlayer CLICK_SOUND = loadMediaPlayer("/sounds/click.wav");
	public static void playClickSound() { play(CLICK_SOUND); }

	public static final MediaPlayer NEW_MISSION_SOUND = loadMediaPlayer("/sounds/newMission.wav");
	public static void playNewMissionSound() { play(NEW_MISSION_SOUND); }

	public static final MediaPlayer ACCEPT_MISSION_SOUND = loadMediaPlayer("/sounds/acceptMission.wav");
	public static void playAcceptMissionSound() { play(ACCEPT_MISSION_SOUND); }

	public static final MediaPlayer MISSION_SUCCESS_SOUND = loadMediaPlayer("/sounds/missionSuccess.wav");
	public static void playMissionSuccessSound() { play(MISSION_SUCCESS_SOUND); }

	public static final MediaPlayer ERROR_SOUND = loadMediaPlayer("/sounds/error.wav");
	public static void playErrorSound() { play(ERROR_SOUND); }

	public static final MediaPlayer ATTACK_SOUND = loadMediaPlayer("/sounds/attack.wav");
	public static void playAttackSound() { play(ATTACK_SOUND); }

	public static final MediaPlayer BUTTON_HOVER_SOUND = loadMediaPlayer("/sounds/buttonHover.wav");
	public static void playButtonHoverSound() { play(BUTTON_HOVER_SOUND); }

	public static final MediaPlayer REJECT_MISSION_SOUND = loadMediaPlayer("/sounds/rejectMission.wav");
	public static void playRejectMissionSound() { play(REJECT_MISSION_SOUND); }

	public static final MediaPlayer INTERRUPTION_SOUND = loadMediaPlayer("/sounds/interruption.mp3");
	public static void playInterruptionSound() {
		if (INTERRUPTION_SOUND != null) {
			INTERRUPTION_SOUND.setCycleCount(MediaPlayer.INDEFINITE);
			INTERRUPTION_SOUND.play();
		}
	}
	public static void stopInterruptionSound() {
		if (INTERRUPTION_SOUND != null) {
			INTERRUPTION_SOUND.stop();
		}
	}

	public static final MediaPlayer PURCHASE_SOUND = loadMediaPlayer("/sounds/purchase.mp3");
	public static void playPurchaseSound() { play(PURCHASE_SOUND); }
}
