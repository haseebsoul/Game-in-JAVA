/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package game;

import javax.swing.*;
import java.awt.*;
import java.util.Random;
/**
 *
 * @author taufi
 */
public class Game extends JPanel implements Runnable{

/**
* @param args the command line arguments
*/
    public static final int WIDTH=840;
    public static final int HEIGHT=677;  
    private Thread thread;
    private boolean running=false;
    public static boolean paused = false;
    private Handler handler;
    private HUD hud;
    private Menu menu;
    private Shop shop;
    private Random r;
    private Spawn spawner;
    public int diff=0;// 0=normal     1= hard

   
    public enum State
    {
       Menu,
       Help,
       Game,
       Select,
       Shop,
       End
    };
    
    public static State gameState = State.Menu;
    
    public Game() {

        handler=new Handler();        
        hud = new HUD();
        shop = new Shop(handler,hud);
        menu =new Menu(this,handler,hud);
        this.addKeyListener(new KeyInput(handler));
        this.setFocusable(true);
        this.addMouseListener(menu);
        this.addMouseListener(shop);
        
        AudioPlayer.Load(); 
        AudioPlayer.playMusic("Menu_music");
        
        // START WINDOW FRAME 
        JFrame frame = new JFrame("SNAKE ESCAPE RUN");
        frame.setSize(WIDTH,HEIGHT);
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.setResizable(false);
        frame.setLocationRelativeTo(null);
        frame.add(this);
        frame.setVisible(true);
        start();
       // END WINDOW FRAME 
        
        spawner = new Spawn(handler,hud,this);
 
        r=new Random();
        
        if(gameState == State.Game)
        {
           handler.addObj(new Player(WIDTH/2-32,HEIGHT/2-32,ID.Player,handler));
           handler.addObj(new BasicEnemy(r.nextInt(WIDTH -40),r.nextInt(HEIGHT -40),ID.BasicEnemy,handler)); 
           AudioPlayer.playMusic("Game_music");
        }else
        {
            for(int i=0; i<=35;i++)
            {
                handler.addObj(new MenuParticles(r.nextInt(WIDTH),r.nextInt(HEIGHT),ID.MenuParticles,handler));
            }
        }
        
    }

    public synchronized void start() {
        thread = new Thread(this);
        thread.start();
        running = true;
    }

    public synchronized void stop() {
        try {
            thread.join();
            running = false;
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    @Override
    public void run() {
        long lastTime = System.nanoTime();
        double amountOfTicks = 60.0;
        double ns = 1000000000 / amountOfTicks;
        double delta = 0.0;
        long timer = System.currentTimeMillis();
        int frames = 0;

        while (running) {
            long now = System.nanoTime();
            delta += (now - lastTime) / ns;
            lastTime = now;

            while (delta >= 1) {
                tick();
                delta--;
            }

            if (running) {
                render();
                frames++;
            }

            if (System.currentTimeMillis() - timer > 1000) {
                timer += 1000;
//                System.out.println("FPS: " + frames);
                frames = 0;
            }
        }
        stop();
    }

    private void tick() {
     
        if(gameState == State.Game)
        {
            if(!paused)
            {
                handler.tick();
                spawner.tick();
                hud.tick();
                
                
               if(HUD.HEALTH <= 0)
                {
                    HUD.HEALTH=100;  
                    gameState = State.End;
                    handler.clearEnemies();
                    AudioPlayer.playMusic("Menu_music");
                    AudioPlayer.stopMusic("Game_music");

                   for(int i=0; i<=35;i++)
                    {
                        handler.addObj(new MenuParticles(r.nextInt(WIDTH),r.nextInt(HEIGHT),ID.MenuParticles,handler));
                    }
                }                
            }
        }else if(gameState == State.Menu || gameState == State.Help || gameState == State.End || gameState == State.Select)
        {
            menu.tick();
            handler.tick();
        }
    }

    private void render() {
        repaint();
    }

    @Override
    protected void paintComponent(Graphics g) {
        super.paintComponent(g);
        g.setColor(Color.BLACK);
        g.fillRect(0, 0,WIDTH, HEIGHT);
        
                if(paused)
        {
            g.setColor(Color.white);
            g.drawString("Paused", 10, 130);
        }
        
        
        if(gameState == State.Game)
        {
            hud.render(g);
            handler.render(g);
        }else if(gameState == State.Shop)
        {
            shop.render(g);
        }else if(gameState == State.Menu || gameState == State.Help || gameState == State.End || gameState == State.Select)
        {
            menu.render(g);
            handler.render(g);
        }
        
    }
    
    
    public static int clamp(int var,int min,int max)
    {
        if(var >= max){
            return var = max;
        }else if(var <= min){
            return var=min;
        }else{
            return var;
        }
    }
    
    public static void main(String[] args) {
        // TODO code application logic here
      new Game();
        
    }
  
}
