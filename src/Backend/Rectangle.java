package Backend;

import java.awt.*;
import java.util.Map;

public class Rectangle extends Shape {
    private  double width;
    private  double height;
    private static int counter = 0;

    public Rectangle() {
        super();
    }

    public Rectangle(double x)
    {
        super();
    }
    public void setWidth(double d)
    {
        this.width = d;
    }
    public static void incrementCounter() {
        counter++;
    }
    public static int getCount() {
        return counter;
    }
    public double getHeight() {
        return height;
    }
    public static void resetCounter() {
        counter = 0;
    }
    @Override
    public void draw(Graphics canvas) {

            width=getProperties().get("width");
            height=getProperties().get("height");
            Graphics2D g2d = (Graphics2D) canvas;


            g2d.setColor(this.getColor());


            g2d.drawRect((int) this.getPosition().x, (int) this.getPosition().y, (int) width, (int) height);  // Draw the outline of the square


            if (this.getFillColor() != null) {
                g2d.setColor(this.getFillColor());
                g2d.fillRect((int)this.getPosition().x, (int) this.getPosition().y, (int) width, (int) height);  // Fill the square with the fillColor
            }
        }

    @Override
    public String toString() {
        return "Rectangle,"+(int)getPosition().getX()+","+(int)getPosition().getY()+","+(int)width+","+(int)height+","+getFillColor().getRed()+","+getFillColor().getGreen()+","+getFillColor().getBlue()+","+getColor().getRed()+","+getColor().getGreen()+","+getColor().getBlue();
    }

    @Override
    public Shape fromString(String line) {
        String[] parts = line.split(",");
        int x = Integer.parseInt(parts[1]);
        int y = Integer.parseInt(parts[2]);
        int w = Integer.parseInt(parts[3]);
        int h = Integer.parseInt(parts[4]);
        int fillRed = Integer.parseInt(parts[5]);
        int fillGreen = Integer.parseInt(parts[6]);
        int fillBlue = Integer.parseInt(parts[7]);
        int colorRed = Integer.parseInt(parts[8]);
        int colorGreen = Integer.parseInt(parts[9]);
        int colorBlue = Integer.parseInt(parts[10]);
        Color color = new Color(colorRed, colorGreen, colorBlue);
        Color fillColor = new Color(fillRed, fillGreen, fillBlue);
        Rectangle rectangle=new Rectangle();
        rectangle.setColor(color);
        rectangle.setFillColor(fillColor);
        rectangle.setProperties(Map.of(
                "width", (double) w,
                "height", (double) h
        ));
        rectangle.setPosition(new Point(x,y));
        return rectangle;
    }
}
