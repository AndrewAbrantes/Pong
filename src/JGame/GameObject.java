package src.JGame;

import java.awt.Color;
import java.awt.Font;
import java.awt.Graphics;
import java.awt.Image;
import java.awt.event.KeyEvent;
import java.awt.image.BufferedImage;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Arrays;
import javax.swing.ImageIcon;
import javax.swing.JComponent;

public abstract class GameObject extends JComponent {

    public static final int SCALE_LOW = java.awt.Image.SCALE_FAST;
    public static final int SCALE_MEDIUM = java.awt.Image.SCALE_DEFAULT;
    public static final int SCALE_HIGH = java.awt.Image.SCALE_SMOOTH;

    public enum CollisionShape { Rectangle, Circle, Triangle };

    private boolean drawable = false;
    private boolean collision = false;
    private boolean border = false;
    private boolean childPosRelative = false;
    private Position position;
    private double width;
    private double height;
    private int rotation;
    private ImageIcon image = null;
    private ImageIcon imageRef;
    private BufferedImage scaledImage = null;
    private ArrayList<String> tags = new ArrayList<>();
    private int quality;
    private CollisionShape shape = CollisionShape.Rectangle;
    private boolean hover = false;
    private boolean isText = false;
    private String text = "";
    private int screenWidth = 1000;
    private int screenHeight = 1000;
    private ArrayList<GameObject> children = new ArrayList<>();
    private GameObject referenceImage = null;
    private Image loadedImage;
    private boolean clicked = false;
    private Color color = Color.black;
    private int borderWidth = 1;
    private Font font = null;
    private boolean entered;
    private boolean exited;
    


    // timePassed: time in milliseconds since the previous frame 
    public void Update(Game game, double timePassed) {}

    public void onMouseEnter(Game game) {}
    public void onMouseExit(Game game) {}
    public void onLeftClick(Game game) {}

    // object: the object that has been collided with
    public void onCollision(GameObject object) {}


    // setters for variables


    public final boolean setImage(ImageIcon image, double width, double height, int quality) {
        if (quality!=SCALE_LOW && quality!=SCALE_MEDIUM && quality!=SCALE_HIGH) {
            return false;
        }

        this.referenceImage=null;
        this.width = width;
        this.height = height;
        this.quality = quality;
        this.imageRef = image;
        this.image = new ImageIcon(imageRef.getImage().getScaledInstance((int)(this.width * this.screenWidth), (int)(this.height * this.screenHeight), this.quality));
        this.loadedImage = image.getImage();
        
        // int scaledW = (int)(this.width * this.screenWidth);
        // int scaledH = (int)(this.height * this.screenHeight);
        // // Always scale from the original (full res)
        // this.scaledImage = new BufferedImage(scaledW, scaledH, BufferedImage.TYPE_INT_ARGB);

        // Graphics2D g2 = this.scaledImage.createGraphics();
        // g2.setRenderingHint(RenderingHints.KEY_INTERPOLATION, RenderingHints.VALUE_INTERPOLATION_BICUBIC);
        // g2.setRenderingHint(RenderingHints.KEY_RENDERING, RenderingHints.VALUE_RENDER_QUALITY);
        // g2.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);

        // g2.drawImage((BufferedImage)this.scaledImage, 0, 0, scaledW, scaledH, null);
        // g2.dispose();
        
        return true;
    }

    public final void setImage(GameObject refO) {
        this.referenceImage=refO;
    }

    public final void changeImage(ImageIcon image) {
        //this.image = image;
        this.imageRef = image;
        this.image = new ImageIcon(image.getImage().getScaledInstance((int)(width * this.screenWidth), (int)(height * this.screenHeight), this.quality));
        this.loadedImage = image.getImage();
    }

    public final void changeSize(double width, double height) {
        this.width = width;
        this.height = height;
        // this.image = new ImageIcon(imageRef.getImage().getScaledInstance((int)(width * this.screenWidth), (int)(height * this.screenHeight), this.quality));
    }

    public final void onScreenResize(int newWidth, int newHeight) {
        if (this.image==null) {
            return;
        }
        else if (this.referenceImage!=null) {
            this.referenceImage.onScreenResize(newWidth, newHeight);
        }
        else if (this.screenHeight!=newHeight || this.screenWidth!=newWidth) {
            this.screenWidth = newWidth;
            this.screenHeight = newHeight;
            this.image = new ImageIcon(imageRef.getImage().getScaledInstance((int)(this.width * newWidth), (int)(this.height * newHeight), this.quality));
            this.loadedImage = image.getImage();
        }
        
    }

    public final void setText(String text) {
        this.isText = true;
        this.text = text;
    }

    public final void removeText() {
        this.text = "";
        this.isText = false;
    }

    public final String getText() {
        return this.text;
    }

    public final boolean checkForCollision(GameObject o) {

        // if (o.getCollisionShape() == CollisionShape.Rectangle) {
        //     return (this.getPosition().getX() + this.Width()/2 >= o.getPosition().getX() - (o.Width()/2) &&
        //             this.getPosition().getX() - this.Width()/2 <= o.getPosition().getX() + (o.Width()/2) &&
        //             this.getPosition().getY() + this.Height()/2 >= o.getPosition().getY() - (o.Height()/2) &&
        //             this.getPosition().getY() - this.Height()/2 <= o.getPosition().getY() + (o.Height()/2));
        // }
        // return false;
            return (this.getPosition().getX() + this.Width()/2 >= o.getPosition().getX() - (o.Width()/2) &&
                    this.getPosition().getX() - this.Width()/2 <= o.getPosition().getX() + (o.Width()/2) &&
                    this.getPosition().getY() + this.Height()/2 >= o.getPosition().getY() - (o.Height()/2) &&
                    this.getPosition().getY() - this.Height()/2 <= o.getPosition().getY() + (o.Height()/2));
    }

    public final void setDrawable(boolean drawable) {
        this.drawable = drawable;
    }

    public final void addTag(String tag) {
        this.tags.add(tag);
    }

    public final void addTags(ArrayList<String> tags) {
        for (String t : tags) {
            this.tags.add(t);
        }
    }

    public final void Click() {
        this.clicked = true;
    }

    public final void Unclick() {
        this.clicked = false;
    }

    public final boolean Clicked() {
        return this.clicked;
    }

    public final void setEntered(boolean set) {
        this.entered = set;
    }

    public final boolean Entered() {
        return this.entered;
    }

    public final void setExited(boolean set) {
        this.exited = set;
    }

    public final boolean Exited() {
        return this.exited;
    }

    public final void addTags(String[] tags) {
        this.tags.addAll(Arrays.asList(tags));
    }

    public final String getTag(int index) {
        if (index>=0 && index<this.tags.size()) {
            return this.tags.get(index);
        }   return "";
    }

    public final void setChildrenPositionRelative(boolean set) {
        this.childPosRelative = set;
    } 

    public final boolean getChildrenPositionRelative() {
        return this.childPosRelative;
    }

    public final void removeTag(String tag) {
        this.tags.remove(tag);
    }

    public final void removeTagAll(String tag) {
        while (!this.hasTag(tag)) {
            this.tags.remove(tag);
        }
    }

    public final void clearTags() {
        this.tags.clear();
    }

    public final void setCollision(boolean collision) {
        this.collision = collision;
    }

    public final void setRotation(int degrees) {
        this.rotation = degrees;
    }

    public final void setRotation(double radians) {
        this.rotation = (int)(Math.toDegrees(radians));
    }

    public final void setLocation(Position location) {
        this.position = location;
    }

    public final void setCollisionShape(CollisionShape shape) {
        this.shape = shape;
    }

    public final void setBorderWidth(int width) {
        this.borderWidth = width;
    }

    public int getBorderWidth() {
        return this.borderWidth;
    }

    public final void setFont(Font font) {
        this.font = font;
    }

    public Font getFont() {
        return this.font;
    }

    public final void setColor(Color color) {
        this.color = color;
    }

    public Color getColor() {
        return this.color;
    }

    public final void Shift(double x, double y) {
        this.position.setX(this.position.getX() + x);
        this.position.setY(this.position.getY() + y);
    }




    // getters for variables 

    public final ImageIcon getImage() {
        if (this.referenceImage==null) {
            return this.image;
        }
        else {
            return this.referenceImage.getImage();
        }
        
    }

    public final ImageIcon getImageRef() {
        return this.imageRef;
    }

    public final BufferedImage render() throws IOException {
        //load in image
        // BufferedImage img = ImageIO.read(GameObject.class.getResource("path"));

        BufferedImage bi = new BufferedImage(
            this.image.getIconWidth(),
            this.image.getIconHeight(),
            BufferedImage.TYPE_INT_RGB);
        Graphics g = bi.createGraphics();
        this.image.paintIcon(null, g, 0,0);
        g.dispose();
        this.setDoubleBuffered(true);

        return bi;
    }

    public void setBorder(boolean border) {
        this.border = border;
    }

    public boolean hasBorder() {
        return this.border;
    }

    public final boolean isDrawable() {
        return this.drawable;
    }
    
    public final boolean hasTag(String tag) {
        return this.tags.contains(tag);
    }

    public final boolean hasCollision() {
        return this.collision;
    }
    public final int getRotationDegrees() {
        return this.rotation;
    }

    public final double getRotationRadians() {
        return Math.toRadians(this.rotation);
    }

    public final Position getPosition() {
        return this.position;
    }

    public final double Width() {
        if (this.referenceImage!=null) {
            return this.referenceImage.Width();
        }
        return this.width;
    }

    public final double Height() {
        if (this.referenceImage!=null) {
            return this.referenceImage.Height();
        }
        return this.height;
    }

    public final CollisionShape getCollisionShape() {
        return this.shape;
    }

    public final void setHovered(boolean hover) {
        this.hover = hover;
    }

    public final boolean isHovered() {
        return this.hover;
    }

    public final void setScreenDimensions(int x, int y) {

        if (this.screenWidth!=x || this.screenHeight!=y) {
            this.onScreenResize(x, y);
            if (this.referenceImage!=null) {
                this.referenceImage.onScreenResize(x, y);
            }
        }
        this.screenWidth = x;
        this.screenHeight = y;

        for (GameObject o : this.children) {
            o.setScreenDimensions(x, y);
        }
    }

    public final void addChild(GameObject child) {
        this.children.add(child);
    }

    public final void removeChild(GameObject child) {
        this.children.remove(child);
    }

    public final ArrayList<GameObject> getChildren() {
        return this.children;
    }
    public Image Image() {
        if (this.referenceImage!=null) {
            return this.referenceImage.Image();
        }
        return this.loadedImage;
    }

    public void onKeyPress(KeyEvent e) {
        
    }

    public void onKeyReleased(KeyEvent e) {

    }



}
