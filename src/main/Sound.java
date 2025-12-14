package main;

import java.net.URL;

import javax.sound.sampled.AudioInputStream;
import javax.sound.sampled.AudioSystem;
import javax.sound.sampled.Clip;
import javax.sound.sampled.FloatControl;

public class Sound {
	Clip clip;
	FloatControl volumeControl;
	URL soundURL[] = new URL[30];
	
	public Sound() {
		
		soundURL[0] = getClass().getResource("/sound/meleeatk.wav");
		soundURL[1] = getClass().getResource("/sound/wewish.wav");
		soundURL[2] = getClass().getResource("/sound/contactmon.wav");
		soundURL[3] = getClass().getResource("/sound/Fireball.wav");
		soundURL[4] = getClass().getResource("/sound/levelup.wav");
		soundURL[5] = getClass().getResource("/sound/drink.wav");
		soundURL[6] = getClass().getResource("/sound/shield.wav");
		soundURL[7] = getClass().getResource("/sound/sword.wav");
		soundURL[8] = getClass().getResource("/sound/openchest.wav");
		soundURL[9] = getClass().getResource("/sound/key.wav");
		soundURL[10] = getClass().getResource("/sound/door1.wav");
		soundURL[11] = getClass().getResource("/sound/takedamage.wav");
		soundURL[12] = getClass().getResource("/sound/wink.wav");
	}
	public void setFile(int i) {
		try {
			AudioInputStream ais = AudioSystem.getAudioInputStream(soundURL[i]);
			clip = AudioSystem.getClip();
			clip.open(ais);
			
			 volumeControl = (FloatControl) clip.getControl(FloatControl.Type.MASTER_GAIN);
		}catch(Exception e) {
			
		}
	}
	public void play() {
		clip.start();
	}
	public void loop() {
		clip.loop(Clip.LOOP_CONTINUOUSLY);
	}
	public void stop() {
		if (clip != null) { 
	        clip.stop();
	    }
	}
	public void setVolume(float level) {
        if (volumeControl != null) {
            float min = volumeControl.getMinimum();
            float max = volumeControl.getMaximum();
            float newVolume = min + (max - min) * level;
            volumeControl.setValue(newVolume);
        }
    }
}
