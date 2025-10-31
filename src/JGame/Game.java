package src.JGame;

import java.awt.Color;
import java.awt.Dimension;
import java.awt.Graphics;
import java.awt.MouseInfo;
import java.awt.Toolkit;
import java.awt.event.*;
import java.util.ArrayList;
import javax.swing.*;

public class Game extends JFrame implements KeyListener {

    private int RefreshRate;
    private Timer onRefresh;
    private ArrayList<GameObject> objects;
    private Graphics graphics;
    private Color bgColor;
    private int screenWidth, screenHeight;
    private Game game;
    private double frameStart;
    private double frameEnd;
    private double delay;
    private Screen screen;
    private int counter = 0;
    private double fps_timer = 0;
    private ArrayList<KeyEvent> input_buffer = new ArrayList<>();
    private ArrayList<KeyEvent> release_buffer = new ArrayList<>();

    public static final int MS_PER_SECOND = 1000;


    public Game(String title, int FPS, Dimension screenSize, boolean fullscreen, Screen screen) {

        // define default variables
        this.game = this;
        this.objects = new ArrayList<>();
        this.addKeyListener(this);

        this.screenWidth = (int)screenSize.getWidth();
        this.screenHeight = (int)screenSize.getHeight();

        this.setSize(screenSize);
        this.setDefaultCloseOperation(WindowConstants.EXIT_ON_CLOSE);
        this.getContentPane().setBackground(bgColor);
        this.setTitle(title);
        this.bgColor = Color.white;
        this.frameStart = System.nanoTime() / Constants.NANO_PER_MS;
        this.frameEnd = System.nanoTime() / Constants.NANO_PER_MS;
        this.delay = 0;

        // define refresh rate for the screen
        this.RefreshRate = FPS;
        this.screen = screen;
        // this.screen.setDoubleBuffered(true);
        this.screen.setVisible(true);
        this.add(screen);

        

        


        // create the time for the screen that will run FPS amount of times, every time the timer runs it will call update on all added objects 
        this.onRefresh = new Timer((int)((double)Constants.MS_PER_SECOND/this.RefreshRate), 

        new ActionListener() {

            @Override
            public void actionPerformed(ActionEvent e) {


                // calculates delay in between frames
                double timerStart = (double)System.nanoTime() / Constants.NANO_PER_MS;
                frameEnd = (double)System.nanoTime() / Constants.NANO_PER_MS;
                delay = frameEnd - frameStart;
                frameStart = frameEnd;

                fps_timer = fps_timer + (delay / Constants.MS_PER_SECOND);

                try {

                    // check for hover
                    Game.this.screen.setInUpdate(true);
                    java.awt.Point mousePosition = MouseInfo.getPointerInfo().getLocation();
                    for (GameObject o : Game.this.screen.getObjects()) {
                        if (mousePosition.getX() >= (o.getPosition().getX() - (o.Width() / 2)) * Game.this.getWidth() &&
                            mousePosition.getX() < (o.getPosition().getX() + (o.Width() / 2)) * Game.this.getWidth() &&
                            mousePosition.getY() >= (o.getPosition().getY() - (o.Height() / 2)) * Game.this.getHeight() &&
                            mousePosition.getY() < (o.getPosition().getY() + (o.Height() / 2)) * Game.this.getHeight() &&
                            o.isDrawable()) 
                        {
                            if (!o.isHovered()) {
                                o.setHovered(true);
                                o.setEntered(true);
                                o.onMouseEnter(Game.this);
                            }
                        }

                        else if (o.isHovered()) {
                            o.setHovered(false);
                            o.setExited(true);
                            o.onMouseExit(Game.this);
                        }

                        for (KeyEvent key : getInputBuffer()) {
                            o.onKeyPress(key);
                        }
                        for (KeyEvent key : getReleaseBuffer()) {
                            o.onKeyReleased(key);
                        }

                        for (GameObject collider : Game.this.screen.getObjects()) {
                            if (collider!=o && o.checkForCollision(collider)) {
                                o.onCollision(collider);
                            }
                        }

                        o.Update(Game.this, delay);
                        o.setEntered(false);
                        o.setExited(false);

                        
                    }

                    

                    // update all of the game objects
                    try {
                        
                        Game.this.screen.Update(Game.this, delay);
                        
                        Game.this.repaint();
                    } catch (Exception err) {
                        err.printStackTrace();
                    }

                    for (GameObject o : Game.this.screen.getObjects()) {
                        o.Unclick();
                    }
                }
                catch (Exception error) {
                    error.printStackTrace();
                }
                Game.this.screen.setInUpdate(false);

                // add or remove objects placed in the buffer of the screen
                if (!Game.this.screen.addBufferEmpty()) {
                    Game.this.screen.addBuffer();
                }
                if (!Game.this.screen.removeBufferEmpty()) {
                    Game.this.screen.removeBuffer();
                }

                Game.this.clearBuffers();
                
                
                counter++;

                if (fps_timer>=1) {
                    fps_timer = 0;
                    
                    System.out.println("FPS: "+counter);
                    counter = 0;
                    // System.gc();
                }

                double timerEnd = (double)System.nanoTime() / Constants.NANO_PER_MS;
                System.out.println("Frame Time: " + (timerEnd - timerStart));
                System.out.println("Delay: " + (delay));
          

            }
        }
        
        
        );

        getContentPane().addComponentListener(new ComponentAdapter() {
        	public void componentResized(ComponentEvent e) {

                screenWidth = getWidth();
                screenHeight = getHeight();

                ArrayList<GameObject> screenObjects = screen.getObjects();
                for (GameObject o : objects) {
                    o.onScreenResize(screenWidth, screenHeight);
                }
                for (GameObject o : screenObjects) {
                    o.onScreenResize(screenWidth, screenHeight);
                }
            }
         });

         /////// Mouse Listener ////////
        this.addMouseListener(new MouseAdapter() {

            @Override
            public void mousePressed(MouseEvent e) {

                for (GameObject o : Game.this.screen.getObjects()) {
                    // get location of mouse click
                    if (e.getPoint().getX() >= (o.getPosition().getX() - (o.Width() / 2)) * Game.this.getWidth() &&
                        e.getPoint().getX() < (o.getPosition().getX() + (o.Width() / 2)) * Game.this.getWidth() &&
                        e.getPoint().getY() >= (o.getPosition().getY() - (o.Height() / 2)) * Game.this.getHeight() &&
                        e.getPoint().getY() < (o.getPosition().getY() + (o.Height() / 2)) * Game.this.getHeight() &&
                        o.isDrawable()) 
                    {
                        o.Click();
                        o.onLeftClick(Game.this);
                    }
                }

                
        }}); // end addMouseListener();


        if (fullscreen) {
            this.setUndecorated(true);
            this.setSize((int)Toolkit.getDefaultToolkit().getScreenSize().getWidth(), (int)Toolkit.getDefaultToolkit().getScreenSize().getHeight());
        }
        this.setVisible(true);
        this.onRefresh.start();
        
        
        
        
    }






    // setters
    public final void addObject(GameObject o) {
        this.objects.add(o);
    }

    public final void removeObjects() {
        this.objects.clear();
    }

    public final void removeObject(GameObject o) {
        this.objects.remove(o);
    }

    public final void setScreenTitle(String title) {
        this.setTitle(title);
    }

    public final void setScreenResizeable(boolean resizeable) {
        this.setResizable(resizeable);
    }

    public final void setRefreshRate(int RefreshRate) {
        this.RefreshRate = RefreshRate;
    }

    public final void setScreen(Screen screen) {
        this.screen = screen;
        this.getContentPane().removeAll();
        this.getContentPane().add(screen);
        this.revalidate();  
        this.repaint();     
    }


    // getters

    public final int getScreenWidth() {
        return this.getWidth();
    }

    public final int getScreenHeight() {
        return this.getHeight();
    }

    public final Screen getScreen() {
        return this.screen;
    }

    @Override
    public void keyTyped(KeyEvent e) {
        // input_buffer.add(e);
    }

    @Override
    public void keyPressed(KeyEvent e) {
        this.input_buffer.add(e);
    }

    @Override
    public void keyReleased(KeyEvent e) {
        this.release_buffer.add(e);
    }

    public ArrayList<KeyEvent> getInputBuffer() {
        return this.input_buffer;
    }

    public ArrayList<KeyEvent> getReleaseBuffer() {
        return this.release_buffer;
    }

    public void clearBuffers() {
        this.input_buffer.clear();
        this.release_buffer.clear();
    }




}