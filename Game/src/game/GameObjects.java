/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package game;

import java.awt.Graphics;
import java.awt.Rectangle;

/**
 *
 * @author taufi
 */
public abstract class GameObjects {
    
    protected float x,y;
    protected ID id;
    protected float velx, vely;
    
    public GameObjects(float x,float y,ID id)
    {
       this.x=x;
       this.y=y;
       this.id=id;
    }
    
    public abstract void tick();
    public abstract void render(Graphics g);
    public abstract Rectangle getbounds();

    public float getX() {
        return x;
    }

    public void setX(int x) {
        this.x = x;
    }

    public float getY() {
        return y;
    }

    public void setY(int y) {
        this.y = y;
    }

    public ID getId() {
        return id;
    }

    public void setId(ID id) {
        this.id = id;
    }

    public float getVelx() {
        return velx;
    }

    public void setVelx(int velx) {
        this.velx = velx;
    }

    public float getVely() {
        return vely;
    }

    public void setVely(int vely) {
        this.vely = vely;
    }
 
    
    
}
