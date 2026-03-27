package utils;

//Library Imports
import javax.sound.sampled.UnsupportedAudioFileException;
import java.io.IOException;
import javax.sound.sampled.LineUnavailableException;
import java.lang.InterruptedException;
import javax.sound.sampled.Clip;
import javax.sound.sampled.AudioSystem;
import java.util.concurrent.TimeUnit;
import java.io.File;

/**
 * The Music player class provides utilites and tools to simplify playing music in java
 */
public class MusicPlayer{

    private File file;
    private Clip clip;
    
    /**
     * constructor for the MusicPlayer class
     * @throws InterruptedException
     * @throws LineUnavailableException
     * @throws IOException
     * @throws UnsupportedAudioFileException
     */
    public MusicPlayer() throws InterruptedException, LineUnavailableException, IOException, UnsupportedAudioFileException {
        this.clip = AudioSystem.getClip();
    }
    
    /**
     * Sets the music to a .mid file
     * @param file ~ a .mid file
     * @throws InterruptedException
     * @throws LineUnavailableException
     * @throws IOException
     * @throws UnsupportedAudioFileException

     */
    public void setMusic(File file) throws InterruptedException, LineUnavailableException, IOException, UnsupportedAudioFileException {
        this.clip.open(AudioSystem.getAudioInputStream(file));
    }

    /**
     * Plays the music
     * @throws InterruptedException
     * @throws LineUnavailableException
     * @throws IOException
     * @throws UnsupportedAudioFileException

     */
    public void play(){
        this.clip.start();
    }

    /**
     * Stops the music
     */
    public void stop(){
        this.clip.stop();
    }

    public boolean playing(){
        return this.clip.isRunning();
    }
}
