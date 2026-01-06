/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package game;

import game.Game.State;
import java.awt.event.KeyEvent;
import java.awt.event.KeyListener;

/**
 *
 * @author taufi
 */
public class KeyInput implements KeyListener {
    private final Handler handler;
    private Boolean[] keyDown =new Boolean[8];
    
    //Game game;

    public KeyInput(Handler handler) {
        this.handler = handler;
       // this.game=game;
        
        for(int i=0;i<8;i++)
        {
            keyDown[i]=false;
        }
    }

    @Override
    public void keyPressed(KeyEvent e) {
        int key = e.getKeyCode();

        // Loop through all game objects and check if it's a Player
        for (int i=0;i<handler.obj.size();i++) {
            GameObjects tempObject=handler.obj.get(i);
            if (tempObject.getId() == ID.Player) {
                switch (key) {
                    case KeyEvent.VK_UP:
                    case KeyEvent.VK_W:
                        tempObject.setVely(-handler.spd);// Move up
                        keyDown[0]=true;
                        keyDown[1]=true;
                        break;
                    case KeyEvent.VK_DOWN:
                    case KeyEvent.VK_S:
                        tempObject.setVely(handler.spd);  // Move down
                        keyDown[2]=true;
                        keyDown[3]=true;
                        break;
                    case KeyEvent.VK_LEFT:
                    case KeyEvent.VK_A:
                        tempObject.setVelx(-handler.spd); // Move left
                        keyDown[4]=true;
                        keyDown[5]=true;
                        break;
                    case KeyEvent.VK_RIGHT:
                    case KeyEvent.VK_D:
                        tempObject.setVelx(handler.spd);  // Move right
                        keyDown[6]=true;
                        keyDown[7]=true;
                        break;
                }
            }
        }
        
        
        if(key == KeyEvent.VK_P) 
        {
            if(Game.paused)
            {
               Game.paused = false; 
            }else
            {
                Game.paused = true;
            }
            
        }
        
        if(key == KeyEvent.VK_ESCAPE)
        {
            System.exit(0);
        }
        if(key == KeyEvent.VK_SPACE)
        {
            if(Game.gameState == State.Game)
            {
                Game.gameState = State.Shop;
            }else if(Game.gameState == State.Shop)
            {
                Game.gameState = State.Game;
            }
        }
    }
    @Override
    public void keyTyped(KeyEvent e) {
        
    }

    @Override
    public void keyReleased(KeyEvent e) {
        int key=e.getKeyCode();
        
        for(int i=0;i < handler.obj.size();i++)
        {
           GameObjects tempObject=handler.obj.get(i);
           if(tempObject.getId()== ID.Player)
           {
              switch (key) {
                    case KeyEvent.VK_UP:
                    case KeyEvent.VK_DOWN:
                    case KeyEvent.VK_W:
                    case KeyEvent.VK_S:
                        keyDown[0]=true;
                        keyDown[1]=true;
                        keyDown[2]=true;
                        keyDown[3]=true;
                        tempObject.setVely(0); // Stop vertical movement
                        break;
                    case KeyEvent.VK_LEFT:
                    case KeyEvent.VK_RIGHT:
                    case KeyEvent.VK_A:
                    case KeyEvent.VK_D:
                        keyDown[4]=true;
                        keyDown[5]=true;
                        keyDown[6]=true;
                        keyDown[7]=true;
                        tempObject.setVelx(0); // Stop horizontal movement
                        break;
                } 
           }
        }
    }
    
}
