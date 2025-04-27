package core;

import javax.sound.sampled.*;
import java.io.File;
import java.io.IOException;

public class BackgroundSound {
    private static Clip bgAudio;

    public void menuPlayer(String file) throws UnsupportedAudioFileException, IOException, LineUnavailableException {
        AudioInputStream audio = AudioSystem.getAudioInputStream(new File(file));
        bgAudio = AudioSystem.getClip();
        bgAudio.open(audio);
        bgAudio.loop(Clip.LOOP_CONTINUOUSLY);
        bgAudio.start();

    }

    public void movementPlayer (String file) throws UnsupportedAudioFileException, IOException, LineUnavailableException {
        AudioInputStream audio = AudioSystem.getAudioInputStream(new File(file));
        bgAudio = AudioSystem.getClip();
        bgAudio.open(audio);
        bgAudio.start();
    }


    public static void Stop() {
        if(bgAudio != null && bgAudio.isRunning()) {
            bgAudio.stop();
            bgAudio.close();
        }
    }

}
