package src;

import src.JGame.Screen;

public class GameScreen extends Screen {

    public GameScreen() {

        Background back = new Background();
        Ball ball = new Ball();
        Player p1 = new Player(0.03, 0.5, Player.P1, ball);
        Player p2 = new Player(0.97, 0.5, Player.AI, ball);
        

        this.addObject(back);
        this.addObject(p1);
        this.addObject(p2);
        this.addObject(ball);
    }

}