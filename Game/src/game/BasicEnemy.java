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
public class BasicEnemy extends GameObjects{

    private Handler handler;
    
    public BasicEnemy(int x, int y, ID id,Handler handler) {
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
        
        if(y <=0 || y >= Game.HEIGHT -42)  vely *=-1;
        if(x <=0 || x >= Game.WIDTH -32)  velx *=-1;
        
        handler.addObj(new Trail(x,y,ID.Trail,Color.MAGENTA,16,16,0.02f,handler));
    }

    @Override
    public void render(Graphics g) {
        g.setColor(Color.MAGENTA);
        g.fillRect((int)x,(int)y, 16, 16);
    }
    
}
