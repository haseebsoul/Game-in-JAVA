/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package game;

import java.awt.Color;
import java.awt.Graphics;

/**
 *
 * @author taufi
 */
public class HUD {
    
    public int bounds =0;
    public static int HEALTH=100;
    private int greenvalue=255;
    
    private int score=0;
    private int level=1;
    
    public void tick()
    {
       HEALTH = Game.clamp(HEALTH, 0, 100 + (bounds/2)); 
       greenvalue= HEALTH * 2;
       greenvalue=Game.clamp( greenvalue, 0, 255);
       
       score++;
    }
    
    public void render(Graphics g)
    {
        // HEALTH BAR
        g.setColor(Color.gray);
        g.fillRect(10, 15, 200 + bounds, 30);
        g.setColor(new Color(75,greenvalue,0));
        g.fillRect(10, 15, HEALTH * 2, 30);
        g.setColor(Color.white);
        g.drawRect(10, 15, 200 + bounds, 30);
        
        // SCORE AND LEVEL
        g.drawString("Score: "+ score, 10, 60);
        g.drawString("Level: "+ level, 10, 80);
        
    }

    public void setScore(int score) {
        this.score = score;
    }

    public int getScore() {
        return score;
    }

    public int getLevel() {
        return level;
    }

    public void setLevel(int level) {
        this.level = level;
    }
    
    
}
