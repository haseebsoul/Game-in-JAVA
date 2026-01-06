/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package game;

import static game.Game.HEIGHT;
import static game.Game.WIDTH;
import java.util.Random;

/**
 *
 * @author taufi
 */
public class Spawn {

    private Handler handler;
    private HUD hud;
    private Game game;
    private Random r=new Random();
    
    private int scoreKeep; 
    
    public Spawn(Handler handler,HUD hud,Game game) 
    {
        this.handler=handler;
        this.hud=hud;
        this.game=game;
    }
    
    public void tick()
    {
        scoreKeep++;
        
        if(scoreKeep >=350)
        {
            scoreKeep=0;
            hud.setLevel(hud.getLevel()+1);
            
           if(game.diff == 0)
           {
               if(hud.getLevel()==2)
                {
                    handler.addObj(new BasicEnemy(r.nextInt(WIDTH -40),r.nextInt(HEIGHT -40),ID.BasicEnemy,handler));
                }else if(hud.getLevel()==4)
                {
                     handler.addObj(new BasicEnemy(r.nextInt(WIDTH -30),r.nextInt(HEIGHT -70),ID.BasicEnemy,handler));
                     handler.addObj(new BasicEnemy(r.nextInt(WIDTH -70),r.nextInt(HEIGHT -30),ID.BasicEnemy,handler));
                }else if(hud.getLevel()==6)
                {
                     handler.addObj(new FastEnemy(r.nextInt(WIDTH -20),r.nextInt(HEIGHT -60),ID.FastEnemy,handler));
                     handler.addObj(new FastEnemy(r.nextInt(WIDTH -60),r.nextInt(HEIGHT -20),ID.FastEnemy,handler));
                }else if(hud.getLevel()==8)
                { 
                    handler.addObj(new SmartEnemy(r.nextInt(WIDTH -40),r.nextInt(HEIGHT -40),ID.SmartEnemy,handler));
                }else if(hud.getLevel()==9)
                {
                    handler.addObj(new SmartEnemy(r.nextInt(WIDTH -40),r.nextInt(HEIGHT -40),ID.SmartEnemy,handler));
                }else if(hud.getLevel()==12)
                { 
                    handler.clearEnemies();
                    handler.addObj(new EnemyBoss((WIDTH/2) -45,-10,ID.EnemyBoss,handler));
                }               
           }else if(game.diff == 1)
           {
               if(hud.getLevel()==2)
                {
                    handler.addObj(new HardEnemy(r.nextInt(WIDTH -40),r.nextInt(HEIGHT -70),ID.BasicEnemy,handler));
                    handler.addObj(new HardEnemy(r.nextInt(WIDTH -50),r.nextInt(HEIGHT -40),ID.BasicEnemy,handler));
                    handler.addObj(new HardEnemy(r.nextInt(WIDTH -70),r.nextInt(HEIGHT -50),ID.BasicEnemy,handler));
                    handler.addObj(new HardEnemy(r.nextInt(WIDTH -40),r.nextInt(HEIGHT -70),ID.BasicEnemy,handler));
                    handler.addObj(new HardEnemy(r.nextInt(WIDTH -30),r.nextInt(HEIGHT -20),ID.BasicEnemy,handler));
                    handler.addObj(new HardEnemy(r.nextInt(WIDTH -20),r.nextInt(HEIGHT -70),ID.BasicEnemy,handler));
                }else if(hud.getLevel()==4)
                {
                    handler.addObj(new HardEnemy(r.nextInt(WIDTH -40),r.nextInt(HEIGHT -60),ID.BasicEnemy,handler));
                    handler.addObj(new HardEnemy(r.nextInt(WIDTH -30),r.nextInt(HEIGHT -70),ID.BasicEnemy,handler));
                }else if(hud.getLevel()==6)
                {
                    handler.addObj(new FastEnemy(r.nextInt(WIDTH -20),r.nextInt(HEIGHT -50),ID.FastEnemy,handler));
                    handler.addObj(new FastEnemy(r.nextInt(WIDTH -50),r.nextInt(HEIGHT -30),ID.FastEnemy,handler));
                    handler.addObj(new FastEnemy(r.nextInt(WIDTH -30),r.nextInt(HEIGHT -20),ID.FastEnemy,handler));
                    handler.addObj(new FastEnemy(r.nextInt(WIDTH -40),r.nextInt(HEIGHT -70),ID.FastEnemy,handler));
                }else if(hud.getLevel()==8)
                { 
                    handler.addObj(new SmartEnemy(r.nextInt(WIDTH -40),r.nextInt(HEIGHT -40),ID.SmartEnemy,handler));
                }else if(hud.getLevel()==9)
                {
                    handler.addObj(new SmartEnemy(r.nextInt(WIDTH -30),r.nextInt(HEIGHT -20),ID.SmartEnemy,handler));
                    handler.addObj(new SmartEnemy(r.nextInt(WIDTH -20),r.nextInt(HEIGHT -50),ID.SmartEnemy,handler));
                }else if(hud.getLevel()==12)
                { 
                    handler.clearEnemies();
                    handler.addObj(new EnemyBoss((WIDTH/2) -45,-10,ID.EnemyBoss,handler));
                }               
           }
            
        }
    }
    
    
}
