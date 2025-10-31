package src;

import javax.swing.ImageIcon;
import src.JGame.Game;
import src.JGame.GameObject;
import src.JGame.Position;

public class Ball extends GameObject {

    private double vertical_speed = 0.32;
    private double horizontal_speed = 0.2;
    private double mHeight = 0.05;
    private double mWidth = mHeight / 1.6;
    private double tot_time = 0;
    private double modifier = 1;

    public Ball() {
        this.setDrawable(true);
        this.setLocation(new Position(0.5, 0.5));
        this.setImage(new ImageIcon("Assets/light_blue.png"), mWidth, mHeight, GameObject.SCALE_LOW);
    }

    @Override 
    public void onCollision(GameObject o) {
        if ((o.hasTag(Player.P2) || o.hasTag(Player.AI)) && this.horizontal_speed > 0) {
            this.horizontal_speed *= -1;
            this.modifier += 0.1;
        }
        else if (o.hasTag(Player.P1) && this.horizontal_speed < 0) {
            this.horizontal_speed *= -1;
            this.modifier += 0.1;
        }
    }

    @Override
    public void Update(Game game, double timePassed) {

        this.tot_time = this.tot_time + timePassed;

        if (this.getPosition().getX() > 1 - (this.mWidth / 2)) {
            this.setLocation(new Position(0.5, 0.5));
            this.horizontal_speed = -0.2;
            this.tot_time = 0;
            this.modifier = 1;
        }
        else if (this.getPosition().getX() < (this.mWidth / 2)) {
            this.setLocation(new Position(0.5, 0.5));
            this.horizontal_speed = 0.2;
            this.tot_time = 0;
            this.modifier = 1;
        }

        if (this.getPosition().getY() > 1 - (this.mHeight / 2)) {
            this.vertical_speed = -0.32;
        }
        else if (this.getPosition().getY() < (this.mHeight / 2)) {
            this.vertical_speed = 0.32;
        }

        if (this.tot_time > 500) {
            this.Shift((timePassed/1000)*this.horizontal_speed*this.modifier, (timePassed/1000)*this.vertical_speed*this.modifier);
        }
        
    }

}