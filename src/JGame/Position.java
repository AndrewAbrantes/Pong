package src.JGame;

public class Position {

    double x;
    double y;
    final int squared = 2;

    public Position(double x, double y) {
        this.x = x;
        this.y = y;
    }

    // sets the x value of the point
    public void setX(double x) {
        this.x = x;
    }

    // sets the y value of the point
    public void setY(double y) {
        this.y = y;
    }

    // gets the x value of the point
    public double getX() {
        return this.x;
    }

    // gets the y value of the point
    public double getY() {
        return this.y;
    }

    public Position Shift(Position shift) {
        return new Position(this.getX()+shift.getX(), this.getY()+shift.getY());
    }

    // returns the distance between this point and the given point in decimal form
    public double distance(Position p) {
        return Math.sqrt(Math.pow((this.getX() - p.getX()),squared) + Math.pow(this.getY() - p.getY(), squared));
    }
}
