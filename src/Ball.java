package src;

import javax.swing.ImageIcon;
import src.JGame.Game;
import src.JGame.GameObject;
import src.JGame.Position;

public class Ball extends GameObject {

    private double vertical_speed = 0.32;
    private double horizontal_speed = 0.2;
    private double mHeight = 0.06;
    private double mWidth = mHeight / 1.6;
    private Player player1;
    private Player player2;
    private double tot_time = 0;
    private double modifier = 1;

    public Ball(Player player1, Player player2) {
        this.player1 = player1;
        this.player2 = player2;
        this.setDrawable(true);
        this.setLocation(new Position(0.5, 0.5));
        this.setImage(new ImageIcon("Assets/light_blue.png"), mWidth, mHeight, GameObject.SCALE_LOW);
    }

    public boolean colliding(GameObject o) {
        return (this.getPosition().getX() + this.Width()/2 >= o.getPosition().getX() - (o.Width()/2) &&
                this.getPosition().getX() - this.Width()/2 <= o.getPosition().getX() + (o.Width()/2) &&
                this.getPosition().getY() + this.Height()/2 >= o.getPosition().getY() - (o.Height()/2) &&
                this.getPosition().getY() - this.Height()/2 <= o.getPosition().getY() + (o.Height()/2));
    }

    @Override
    public void Update(Game game, double timePassed) {

        this.tot_time = this.tot_time + timePassed;

        if (this.colliding(this.player2) && this.horizontal_speed > 0) {
            this.horizontal_speed *= -1;
            this.modifier += 0.1;
        }
        else if (this.colliding(this.player1) && this.horizontal_speed < 0) {
            this.horizontal_speed *= -1;
            this.modifier += 0.1;
        }
        else {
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