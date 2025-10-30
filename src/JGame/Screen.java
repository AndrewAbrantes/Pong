package src.JGame;

import java.awt.BasicStroke;
import java.awt.Color;
import java.awt.Font;
import java.awt.Graphics;
import java.awt.Graphics2D;
import java.awt.Image;
import java.awt.RenderingHints;
import java.awt.image.VolatileImage;
import java.util.ArrayList;
import javax.swing.JLabel;
import javax.swing.JPanel;

public class Screen extends JPanel{

    private final double HALF = 0.5;
    private ArrayList<GameObject> objects = new ArrayList<>();
    private ArrayList<GameObject> add_buffer = new ArrayList<>();
    private ArrayList<GameObject> remove_buffer = new ArrayList<>();
    private Font font = null;
    private boolean inUpdate = false;

    public void Update(Game game, double timePassed) {}

    public void UpdateObjects(Game game, double timePassed) {
        for (GameObject o : this.objects) {
            o.Update(game, timePassed);
        }
    }

    public Screen() {
        this.setDoubleBuffered(true);
        this.objects = new ArrayList<GameObject>();
    }


    public final void addObject(GameObject o) {
        if (inUpdate) {
            this.add_buffer.add(o);
        }
        else {
            this.objects.add(o);
        }
    }

    public final int bufsize() {
        return this.add_buffer.size();
    }

    public final void removeObjects() {
        this.remove_buffer.clear();
    }

    public final void removeObject(GameObject o) {
        if (inUpdate) {
            this.remove_buffer.add(o);
        }
        else {
            this.objects.remove(o);
        }
    }

    // This function should not be called outside of game timer
    public final void addBuffer() {
        this.objects.addAll(add_buffer);
        this.add_buffer.clear();
    }

    // This function should not be called outside of game timer
    public final void removeBuffer() {
        this.objects.removeAll(remove_buffer);
        this.remove_buffer.clear();
    }

    // This function should not be called outside of game timer
    public final boolean addBufferEmpty() {
        return this.add_buffer.isEmpty();
    }

    // This function should not be called outside of game timer
    public final boolean removeBufferEmpty() {
        return this.remove_buffer.isEmpty();
    }

    public final ArrayList<GameObject> getObjects() {
        return this.objects;
    }

    public void setFont(Font font) {
        this.font = font;
    }

    public void setInUpdate(boolean set) {
        this.inUpdate = set;
    }

    @Override
    protected void paintComponent(Graphics g) {
        super.paintComponent(g); // clear background + handle double buffering

        int screenWidth = getWidth();
        int screenHeight = getHeight();

        Graphics2D g2 = (Graphics2D) g;
        g2.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);
        g2.setRenderingHint(RenderingHints.KEY_RENDERING, RenderingHints.VALUE_RENDER_QUALITY);

        // apply font
        

        
        

        // draw all game objects
        for (GameObject o : this.objects) {

            // catch the error so failing to draw one object does not crach the entire game
            try {
                o.setScreenDimensions(screenWidth, screenHeight);

                if (o.isDrawable()) {
                    g2.setStroke(new BasicStroke(o.getBorderWidth()));
                    g2.setColor(o.getColor());
                    // set the font to the font of the object if it has a set font
                    if (o.getFont()!=null) {g2.setFont(o.getFont());}
                    // otherwise set the font to the default font of the screen if it has been set
                    else if (this.font != null) {g2.setFont(this.font);}
                    render(g2, o, screenWidth, screenHeight, null);

                    // render children
                    for (GameObject c : o.getChildren()) {
                        g2.setStroke(new BasicStroke(c.getBorderWidth()));
                        g2.setColor(c.getColor());
                        // set the font to the font of the object if it has a set font
                        if (c.getFont()!=null) {g2.setFont(c.getFont());}
                        // otherwise set the font to the default font of the screen if it has been set
                        else if (this.font != null) {g2.setFont(this.font);}
                        render(g2, c, screenWidth, screenHeight, o);
                    }
                }
            } 

            // print error if any of the objects failed to draw
            catch (Exception e) {
                e.printStackTrace();
            }
            
        }
    }

    public void render(Graphics2D g, GameObject o, int screenWidth, int screenHeight, GameObject parent) {
        if (!o.isDrawable()) return;

        int xBound = (int)((o.getPosition().getX() - (o.Width() * HALF)) * screenWidth);
        int yBound = (int)((o.getPosition().getY() - (o.Height() * HALF)) * screenHeight);

        if (parent != null && parent.getChildrenPositionRelative()) {
            xBound = (int)((parent.getPosition().getX() + o.getPosition().getX() - (parent.Width() * HALF)) * screenWidth);
            yBound = (int)((parent.getPosition().getY() + o.getPosition().getY() - (parent.Height() * HALF)) * screenHeight);
        }

        if (o.getText().isEmpty() && o.getImage() != null) {
            //g.drawImage(o.getImage().getImage(), xBound, yBound, null);
            g.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);
            g.setRenderingHint(RenderingHints.KEY_RENDERING, RenderingHints.VALUE_RENDER_QUALITY);
            g.setRenderingHint(RenderingHints.KEY_INTERPOLATION, RenderingHints.VALUE_INTERPOLATION_BICUBIC);
            g.drawImage(o.Image(), xBound, yBound, (int)(o.Width() * screenWidth), (int)(o.Height() * screenHeight), null);
        } else {
            g.drawChars(o.getText().toCharArray(), 0, o.getText().length(), xBound, yBound);
        }

        if (o.hasBorder()) {
            g.drawRect(xBound, yBound, (int)(o.Width() * screenWidth), (int)(o.Height() * screenHeight));
        }
    }
    

}
