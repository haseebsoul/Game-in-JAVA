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
public class HardEnemy extends GameObjects{
    private Handler handler;
    private Random r = new Random();
    
    public HardEnemy(int x, int y, ID id,Handler handler) {
        super(x, y, id);
        this.handler=handler;
        
        velx=6;
        vely=6;
    }
    
    @Override
    public Rectangle getbounds() {
        return new Rectangle((int)x,(int)y,16,16); 
    }

    @Override
    public void tick() {
        
       
        x +=velx;
        y +=vely;
        
        if(y <=0 || y >= Game.HEIGHT -42)
        {
            if(vely < 0)
            {
                vely = -(r.nextInt(7)+1)*-1;
            }else
            {
                vely = (r.nextInt(7)+1)*-1;
            }
        }
        if(x <=0 || x >= Game.WIDTH -32) 
        {
            if(velx < 0)
            {
                velx = -(r.nextInt(7)+1)*-1;
            }else
            {
                velx = (r.nextInt(7)+1)*-1;
            }
        }
        
        handler.addObj(new Trail(x,y,ID.Trail,Color.RED,16,16,0.02f,handler));
    }

    @Override
    public void render(Graphics g) {
        g.setColor(Color.RED);
        g.fillRect((int)x,(int)y, 16, 16);
    }
    
}
