/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package game;

import java.io.File;
import java.io.IOException;
import java.util.HashMap;
import java.util.Map;
import javax.sound.sampled.*;
/**
 *
 * @author taufi
 */
public class AudioPlayer {
    public static Map<String, Clip> soundMap = new HashMap<>();
    public static Map<String, Clip> musicMap = new HashMap<>();

    public static void Load() {
        
        loadMusic("Game_music", "res/Game_music.wav");
        loadMusic("Menu_music", "res/Menu_music.wav");
        loadSound("hit_sound", "res/hit_sound.wav");


    }
       
    private static void loadMusic(String name, String filePath) {
        try {
            File musicFile = new File(filePath);
            AudioInputStream audioInputStream = AudioSystem.getAudioInputStream(musicFile);
            Clip clip = AudioSystem.getClip();
            clip.open(audioInputStream);
            musicMap.put(name, clip);
        } catch (UnsupportedAudioFileException | IOException | LineUnavailableException e) {
            System.err.println("Error loading music: " + filePath);
            e.printStackTrace();
        }
    }
    
    public static void playMusic(String name) {
        Clip clip = musicMap.get(name);
        if (clip != null) {
            clip.loop(Clip.LOOP_CONTINUOUSLY);
            clip.start();
        } else {
            System.err.println("Music not found: " + name);
        }
    }
    
    public static void stopMusic(String name) {
        Clip clip = musicMap.get(name);
        if (clip != null) {
            clip.stop();
        } else {
            System.err.println("Music not found: " + name);
        }
    }

    private static void loadSound(String name, String filePath) {
        try {
            File soundFile = new File(filePath);
            AudioInputStream audioInputStream = AudioSystem.getAudioInputStream(soundFile);
            Clip clip = AudioSystem.getClip();
            clip.open(audioInputStream);
            soundMap.put(name, clip);
        } catch (UnsupportedAudioFileException | IOException | LineUnavailableException e) {
            System.err.println("Error loading sound: " + filePath);
            e.printStackTrace();
        }
    }


    public static void playSound(String name) {
        Clip clip = soundMap.get(name);
        if (clip != null) {
            clip.setFramePosition(0);
            clip.start();
        } else {
            System.err.println("Sound not found: " + name);
        }
    }

}

