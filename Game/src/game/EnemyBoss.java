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
public class EnemyBoss extends GameObjects{
    
    private Handler handler;
    private int timer =35;
    private int timer2=80;
    Random r=new Random();
    
    
    public EnemyBoss(int x, int y, ID id,Handler handler) {
        super(x, y, id);
        this.handler=handler;
        
        velx=0;
        vely=3;
    }
    
    @Override
    public Rectangle getbounds() {
        return new Rectangle((int)x,(int)y,90,90); 
    }

    @Override
    public void tick() {
       
        x +=velx;
        y +=vely;
        
        //CODE FOR TIMER 
        if(timer<=0)
        {
            vely=0;
        }else
        {
            timer--;
        }
        
        //CODE FOR TIMER 2
        if(timer <=0)
        {
            timer2--;
        }
        if(timer2 <=0)
        {
            if(velx == 0) velx=3;
            int spawn=r.nextInt(10);
            if(spawn == 0)
            {
                handler.addObj(new BossBullets((int)x + 50,(int)y + 50,ID.BasicEnemy,handler));
            }
        }
        
        
        //if(y <=0 || y >= Game.HEIGHT -42)  vely *=-1;
        if(x <=0 || x >= Game.WIDTH -94)  velx *=-1;
        
        //handler.addObj(new Trail(x,y,ID.Trail,Color.red,90,90,0.02f,handler));
    }

    @Override
    public void render(Graphics g) {
        g.setColor(new Color(139,0,0));
        g.fillRect((int)x,(int)y, 90, 90);
    }
    
}

