package com.generaltest.ds.adopter;

public class MediaAdapter implements MediaPlayer {
	
	private AdvancedMediaPlayer advancedMusicPlayer;
	
	public MediaAdapter() {
		this.advancedMusicPlayer = new AdvancedMediaPlayer();
	}

	@Override
	public void play(String audioType, String fileName) {
		
		if(audioType.equalsIgnoreCase("vlc")) {
			advancedMusicPlayer.playVLC(fileName);
		}
		
	}

}
