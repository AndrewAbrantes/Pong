package src;

import javax.swing.ImageIcon;
import src.JGame.GameObject;
import src.JGame.Position;

public class Background extends GameObject {


    public Background() {
        this.setLocation(new Position(0.5,0.5));
        this.setImage(new ImageIcon("Assets/black.png"), 1.01, 1.01, GameObject.SCALE_LOW);
        this.setDrawable(true);
    }



}