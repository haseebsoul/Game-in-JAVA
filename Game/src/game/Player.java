/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package game;

import java.awt.Color;
import java.awt.Graphics;
import java.awt.Rectangle;
import java.util.Random;

/**
 *
 * @author taufi
 */
public class Player  extends GameObjects {
    
    Random r =new Random();
    Handler handler;
    
    public Player(int x, int y, ID id,Handler handler) {
        super(x, y, id);
        this.handler=handler;
    }
    
    @Override
    public void tick() {
        x +=velx;
        y +=vely;
        
        x = Game.clamp((int) x, 0, Game.WIDTH - 46 );
        y = Game.clamp((int) y, 0, Game.HEIGHT - 68);
        
        handler.addObj(new Trail(x,y,ID.Trail,Color.WHITE,32,32,0.04f,handler));

        collision();
    }
    
    private void  collision()
    {
       for(int i=0;i < handler.obj.size();i++)
       {
           GameObjects tempObject= handler.obj.get(i);
           
           if(tempObject.getId() == ID.BasicEnemy ||  tempObject.getId()==ID.FastEnemy || tempObject.getId() == ID.SmartEnemy)
           {
              if(getbounds().intersects(tempObject.getbounds()))
              {
                  // COLLISION CODE 
                  HUD.HEALTH -= 2;
                  AudioPlayer.playSound("hit_sound");
              }      
           }
       }
    }

    @Override
    public void render(Graphics g) 
    {
        g.setColor(Color.WHITE);
        g.fillRect((int)x,(int)y, 32, 32);
    }

    @Override
    public Rectangle getbounds() {
        return new Rectangle((int)x,(int)y,32,32); 
    }
    
}
