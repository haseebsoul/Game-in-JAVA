/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package game;

import java.awt.Color;
import java.awt.Graphics;
import java.awt.Rectangle;

/**
 *
 * @author taufi
 */
public class SmartEnemy extends GameObjects{
    private Handler handler;
    private GameObjects player;
    
    public SmartEnemy(int x, int y, ID id,Handler handler) {
        super(x, y, id);
        this.handler=handler;
        
        for(int i=0;i<handler.obj.size();i++)
        {
          if(handler.obj.get(i).getId()==ID.Player)
          {
              player=handler.obj.get(i);
          }
        }
    }
    
    @Override
    public Rectangle getbounds() {
        return new Rectangle((int)x,(int)y,16,16); 
    }

    @Override
    public void tick() {
       
        x +=velx;
        y +=vely;
        
         // ALGORITHEM START FOR SMART ENEMY        
        float diffx = x-player.getX()-16;
        float diffy = y-player.getY()-16;
        
        float distance=(float) Math.sqrt( (x-player.getX()) * (x-player.getX()) + (y-player.getY()) * (y-player.getY()) );
        
        velx=((-1/distance)* diffx);
        vely=((-1/distance)* diffy);
        //ALGORITHEM END FOR SMART ENEMY
        
        if(y <=0 || y >= Game.HEIGHT -42)  vely *=-1;
        if(x <=0 || x >= Game.WIDTH -32)  velx *=-1;
        
        handler.addObj(new Trail(x,y,ID.Trail,Color.GREEN,16,16,0.02f,handler));
    }

    @Override
    public void render(Graphics g) {
        g.setColor(Color.GREEN);
        g.fillRect((int)x,(int)y,16,16);
    }
    
}
