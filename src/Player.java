package src;

import java.awt.event.KeyEvent;
import javax.swing.ImageIcon;
import src.JGame.Game;
import src.JGame.GameObject;
import src.JGame.Position;

public class Player extends GameObject {

    private double mWidth = 0.01;
    private double mHeight = 0.12;
    private double speed = 0;
    private double x;
    private double y;
    private Ball ball;
    private double const_speed = 0.35;

    public static final String P1 = "1";
    public static final String P2 = "2";
    public static final String AI = "ai";

    public Player(double x, double y, String player, Ball ball) {
        this.x = x;
        this.y = y;
        this.ball = ball;
        this.setLocation(new Position(x,y));
        this.setImage(new ImageIcon("Assets/blue.png"), mWidth, mHeight, GameObject.SCALE_LOW);
        this.setDrawable(true);
        this.addTag(player);
    }

    @Override
    public void onKeyPress(KeyEvent e) {
        if (this.hasTag(Player.P1) && !this.hasTag(Player.AI)) {
            if (e.getKeyChar() == 'w') {
            this.speed = const_speed*-1;
            }
            else if (e.getKeyChar() == 's') {
                this.speed = const_speed;
            }
        }
        else if (this.hasTag(Player.P2) && !this.hasTag(Player.AI)) {
            if (e.getKeyCode() == (KeyEvent.VK_UP)) {
                this.speed = const_speed*-1;
            }
            else if (e.getKeyCode() == (KeyEvent.VK_DOWN)) {
                this.speed = const_speed;
            }
        }
        
    }

    @Override
    public void onKeyReleased(KeyEvent e) {
        if (this.hasTag(Player.P1) && !this.hasTag(Player.AI)) {
            if (e.getKeyChar() == 'w' && this.speed < 0) {
                this.speed = 0;
            }
            else if (e.getKeyChar() == 's' && this.speed > 0) {
                this.speed = 0;
            }
        }
        else if (this.hasTag(Player.P2) && !this.hasTag(Player.AI)) {
            if (e.getKeyCode() == (KeyEvent.VK_UP) && this.speed < 0) {
                this.speed = 0;
            }
            else if (e.getKeyCode() == (KeyEvent.VK_DOWN) && this.speed > 0) {
                this.speed = 0;
            }
        }
        
    }

    @Override
    public void Update(Game game, double timePassed) {

        if (this.hasTag(Player.AI)) {
            if (this.getPosition().getY() < this.ball.getPosition().getY()) {
                this.speed = const_speed;
            }
            else if (this.getPosition().getY() > this.ball.getPosition().getY()) {
                this.speed = const_speed*-1;
            }
            else {
                this.speed = 0;
            }
        }
        if (this.speed != 0) {
            this.Shift(0, ((timePassed/1000)*this.speed));
        }


        // do not go past bounds
        if (this.getPosition().getY() > 1 - (this.mHeight / 2)) {
            this.setLocation(new Position(this.x, 1 - (this.mHeight / 2)));
        }
        else if (this.getPosition().getY() < (this.mHeight / 2)) {
            this.setLocation(new Position(this.x, (this.mHeight / 2)));
        }
    }



}