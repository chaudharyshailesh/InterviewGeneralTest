package com.generaltest.ds.adopter;


public class AudioPlayer implements MediaPlayer {
	
	private MediaAdapter mediaAdapter;

	@Override
	public void play(String audioType, String fileName) {
		
		if(audioType.equalsIgnoreCase("mp3")) {
			System.out.println("Playing mp3");
		}
		else if(audioType.equalsIgnoreCase("vlc")) {
			mediaAdapter = new MediaAdapter();
			mediaAdapter.play(audioType, fileName);
		}
		
	}

}
