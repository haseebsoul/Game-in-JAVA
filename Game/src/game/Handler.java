/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package game;

import static game.Game.HEIGHT;
import static game.Game.WIDTH;
import java.awt.Graphics;
import java.util.LinkedList;

/**
 *
 * @author taufi
 */
public class Handler {
    LinkedList<GameObjects> obj =new LinkedList<GameObjects>();
    
    public int spd=5;
    
    public void tick()
    {
        for(int i=0;i < obj.size();i++)
        {
            GameObjects tempobj = obj.get(i);
            tempobj.tick();
        }
    }
    
    public void render(Graphics g)
    {
        for(int i=0; i< obj.size();i++)
        {
            GameObjects tempobj= obj.get(i);
            tempobj.render(g);
        }
    }
    
    public void clearEnemies()
    {
        for(int i=0; i< obj.size();i++)
        {
            GameObjects tempobj= obj.get(i);
            
            if(tempobj.getId() == ID.Player)
            {              
                obj.clear();
                if(Game.gameState != Game.State.End)
                {
                    addObj(new Player((int)tempobj.getX(),(int)tempobj.getY(),ID.Player,this));
                }
            }
        }
    }
    
    
    public void addObj(GameObjects obj)
    {
        this.obj.add(obj);
    }
    
    public void removeObj(GameObjects obj)
    {
        this.obj.remove(obj);
    }
}
