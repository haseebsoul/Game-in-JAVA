/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package game;

import static game.Game.HEIGHT;
import game.Game.State;
import static game.Game.WIDTH;
import static game.Game.gameState;
import java.awt.Color;
import java.awt.Font;
import java.awt.Graphics;
import java.awt.event.KeyEvent;
import java.awt.event.MouseEvent;
import java.awt.event.MouseListener;
import java.util.HashMap;
import java.util.Map;
import java.util.Random;
import javax.sound.sampled.Clip;


/**
 *
 * @author taufi
 */
public class Menu implements MouseListener{
    
    private Game game;
    private Handler handler;
    Random r= new Random();
    private HUD hud;
    
    public Menu(Game game,Handler handler, HUD hud)
    {
        this.game=game;
        this.hud=hud;
        this.handler=handler;
    }
    
    public void tick()
    {
        
    }
    
    public void render(Graphics g)
    {
        if(game.gameState == State.Menu)
        {
            Font fnt = new  Font("arial",1,70);
            Font fnt2 = new  Font("arial",1,50);

            g.setFont(fnt);
            g.setColor(Color.white);
            g.drawString("Snake Waves", 200, 100);


            g.drawRect(290, 200, 250, 90);
            g.setFont(fnt2);
            g.drawString("Play", 350, 260);

           // g.setColor(Color.white);
            g.drawRect(290, 350, 250, 90);
            g.drawString("Help", 350, 410);

            //g.setColor(Color.white);
            g.drawRect(290, 500, 250, 90);
            g.drawString("Quit", 350, 560); 
        }else if(game.gameState == State.Help)
        {
            Font fnt = new  Font("arial",1,70);
            Font fnt2 = new  Font("arial",1,50);
            Font fnt3 = new  Font("arial",1,30);
            
            g.setFont(fnt);
            g.setColor(Color.white);
            g.drawString("Help", 325, 100);  
            
            g.setFont(fnt3);
            g.drawString("Press P TO PAUSE The Game", 38, 200);
            g.drawString("Press ESC To Quit The Game", 38, 240);
            g.drawString("Press SPACE TO Go To SHOP MENU", 35, 290);
            g.drawString("Press (W,S,D,A) Or (ARROW KEYS) To Dodge Enemies", 33, 340);
           
            
            g.setFont(fnt2);
            g.drawRect(290, 500, 250, 90);
            g.drawString("Back", 350, 560); 
        }else if(game.gameState == State.End)
        {
            Font fnt = new  Font("arial",1,70);
            Font fnt2 = new  Font("arial",1,50);
            Font fnt3 = new  Font("arial",1,30);
            
            g.setFont(fnt);
            g.setColor(Color.white);
            g.drawString("Game Over", 240, 100);  
            
            g.setFont(fnt3);
            g.drawString("You Lost With A Score Of:"+ hud.getScore(), 200, 200);
            
            g.setFont(fnt2);
            g.drawRect(290, 500, 250, 90);
            g.drawString("Try Again", 300, 560); 
        }else if(game.gameState == State.Select)
        {
            Font fnt = new  Font("arial",1,70);
            Font fnt2 = new  Font("arial",1,50);

            g.setFont(fnt);
            g.setColor(Color.white);
            g.drawString("Select Difficulty", 160, 100);


            g.drawRect(290, 200, 250, 90);
            g.setFont(fnt2);
            g.drawString("Normal", 330, 260);

           // g.setColor(Color.white);
            g.drawRect(290, 350, 250, 90);
            g.drawString("Hard", 350, 410);

            //g.setColor(Color.white);
            g.drawRect(290, 500, 250, 90);
            g.drawString("Back", 350, 560); 
        }
       
    } 
    
    
    @Override
    public void mouseClicked(MouseEvent e) {
    
    }

    @Override
    public void mousePressed(MouseEvent e) {
    
        int mx = e.getX();
        int my = e.getY();
        
        if(game.gameState == State.Menu)
        {
            // PLAY BUTTON
            if(mouseOver(mx,my,290,200,250,90))
            {
                /*game.gameState = State.Game;
                handler.addObj(new Player(WIDTH/2-32,HEIGHT/2-32,ID.Player,handler));
                handler.clearEnemies();
                handler.addObj(new BasicEnemy(r.nextInt(WIDTH -40),r.nextInt(HEIGHT -40),ID.BasicEnemy,handler)); */
                
                game.gameState = State.Select;
                
                AudioPlayer.playMusic("Menu_music");
//                AudioPlayer.playMusic("Game_music");
                return;
            }

            // HELP BUTTON
            if(mouseOver(mx,my,290,350,250,90))
            {
                game.gameState = State.Help;
                AudioPlayer.playMusic("Menu_music");
            }

            // QUIT BUTTON
            if(mouseOver(mx,my,290,500,250,90))
            {
               System.exit(0);
            }
        }
        
        
        if(game.gameState == State.Select)
        {
            // Normal BUTTON
            if(mouseOver(mx,my,290,200,250,90))
            {
                game.gameState = State.Game;
                handler.addObj(new Player(WIDTH/2-32,HEIGHT/2-32,ID.Player,handler));
                handler.clearEnemies();
                handler.addObj(new BasicEnemy(r.nextInt(WIDTH -40),r.nextInt(HEIGHT -40),ID.BasicEnemy,handler)); 
                game.diff = 0;
                
                AudioPlayer.stopMusic("Menu_music");
                AudioPlayer.playMusic("Game_music");
            }

            // HARD BUTTON
            if(mouseOver(mx,my,290,350,250,90))
            {
                game.gameState = State.Game;
                handler.addObj(new Player(WIDTH/2-32,HEIGHT/2-32,ID.Player,handler));
                handler.clearEnemies();
                handler.addObj(new HardEnemy(r.nextInt(WIDTH -40),r.nextInt(HEIGHT -40),ID.BasicEnemy,handler)); 
                game.diff=1;
                
                AudioPlayer.stopMusic("Menu_music");
                AudioPlayer.playMusic("Game_music");
            }

            // BACK BUTTON
            if(mouseOver(mx,my,290,500,250,90))
            {
                game.gameState = State.Menu;
                AudioPlayer.playMusic("Menu_music");
                return;
            }
        }
        
         //BACK BUTTON FOR HELP
            if(game.gameState == State.Help)
            {
                if(mouseOver(mx,my,290, 500, 250, 90))
                {
                   game.gameState = State.Menu;
                   AudioPlayer.playMusic("Menu_music");
                   return;
                }
            }
            
            //Try AGAIN BUTTON FOR GAME
            if(game.gameState == State.End)
            {
                if(mouseOver(mx,my,290, 500, 250, 90))
                {
                   game.gameState = State.Menu;
                   hud.setLevel(1);
                   hud.setScore(0);
                   AudioPlayer.playMusic("Menu_music");
                }
            }
        
    }

    @Override
    public void mouseReleased(MouseEvent e) {
    
    }

    @Override
    public void mouseEntered(MouseEvent e) {
   
    }

    @Override
    public void mouseExited(MouseEvent e) {
    
    }
    
    private boolean mouseOver(int mx,int my,int x, int y,int width, int height)
    {
        if(mx > x && mx < x+width)
        {
            if(my > y && my < y+height)
            {
                return true;
            }else
            {
                return false;
            }
        }else
        {
            return false;
        }
    }

    
}
