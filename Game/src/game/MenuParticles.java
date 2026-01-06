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
public class MenuParticles extends GameObjects{
    private Handler handler;
    private Random r= new Random();
    private Color col;   
        
    public MenuParticles(int x, int y, ID id,Handler handler) {
        super(x, y, id);
        this.handler=handler;
        
        velx=(r.nextInt(9)-4);
        vely=(r.nextInt(9)-4);
        
        if(velx ==0)
        {
            velx=1;
        }else if(vely == 0)
        {
            velx=1;
        }
        
        col = new Color(r.nextInt(255),r.nextInt(255),r.nextInt(255));
        
    }
    
    @Override
    public Rectangle getbounds() {
        return new Rectangle((int)x,(int)y,16,16); 
    }

    @Override
    public void tick() {
       
        x +=velx;
        y +=vely;
        
        if(y <=0 || y >= Game.HEIGHT -42)  vely *=-1;
        if(x <=0 || x >= Game.WIDTH -32)  velx *=-1;
        
        handler.addObj(new Trail(x,y,ID.Trail,col,16,16,0.02f,handler));
    }

    @Override
    public void render(Graphics g) {
        g.setColor(col);
        g.fillRect((int)x,(int)y,16,16);
    }
    
}

