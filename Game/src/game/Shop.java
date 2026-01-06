/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package game;

import java.awt.Color;
import java.awt.Font;
import java.awt.Graphics;
import java.awt.event.MouseEvent;
import java.awt.event.MouseListener;

/**
 *
 * @author taufi
 */
public class Shop implements MouseListener{

    Handler handler;
    HUD hud;
    
    private int B1=450;
    private int B2=250;
    private int B3=200;
    
    public Shop(Handler handler, HUD hud)
    {
        this.handler=handler;
        this.hud=hud;
    }
    
    
    public void render(Graphics g)
    {
        g.setColor(Color.white);
        g.setFont(new Font("arial",1,100));
        g.drawString("Shop", Game.WIDTH/2 - 140, 140);
        
        // BOX 1
        g.setFont(new Font("arial",0,20));
        g.drawString("Upgrade Health", 80, 240);
        g.drawString("Cost : " + B1, 80, 270);
        g.drawRect(60, 200, 200, 90);
        
        // BOX 2
        g.drawString("Upgrade Speed", 340, 240);
        g.drawString("Cost : "+B2, 340, 270);
        g.drawRect(310, 200, 200, 90);
        
        
        // BOX 3
        g.drawString("Refill Health", 600, 240);
        g.drawString("Cost : "+B3, 600, 270);
        g.drawRect(570,200 , 200, 90);
        
        g.drawString("Score : " + hud.getScore(), 330, 390);
        g.drawString("Press Space To Go Back", 300, 450);
    }
    
    
    @Override
    public void mousePressed(MouseEvent e) {
    
        int mx=e.getX();
        int my=e.getY();
        
        //BOX 1
        if(mx >= 60 && mx <= 260)
        {
            if(my >= 200 && my <= 290)
            {
                if(hud.getScore() >= B1)
                {
                    hud.setScore(hud.getScore()-B1);
                    B1 += 200;
                    hud.bounds +=20;
                    hud.HEALTH =(100 + (hud.bounds/2));
                }
            }
        }
        
        //BOX 2
        if(mx >= 310 && mx <= 510)
        {
            if(my >= 200 && my <= 290)
            {
                if(hud.getScore() >= B2)
                {
                    hud.setScore(hud.getScore()-B2);
                    B2 += 100;
                    handler.spd ++;
                }
            }
        }
        
        //BOX 3
        if(mx >= 570 && mx <= 770)
        {
            if(my >= 200 && my <= 290)
            {
                if(hud.getScore() >= B3)
                {
                    hud.setScore(hud.getScore()-B3);
                    B3 += 10;
                    hud.HEALTH =(100 + (hud.bounds/2));
                }
            }
        }
    }

    
    @Override
    public void mouseClicked(MouseEvent e) {
       
    }
    
    
    @Override
    public void mouseReleased(MouseEvent e) {
    
    }

    @Override
    public void mouseEntered(MouseEvent e) {
    
    }

    @Override
    public void mouseExited(MouseEvent e) {
    
    }
    
}
