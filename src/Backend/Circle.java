package Backend;

import Backend.Shape;
import java.awt.*;
import java.awt.geom.*;
import java.util.Map;

public class Circle extends Shape {
   private double radius;
   public static int counter=0;
   public Circle() {
       super();
   }
   public static void incrementCounter() {
       counter++;
   }
   public static void ResetCounter() {
       counter=0;
   }
    public static int getCount() {
        return counter;
    }

    @Override
    public void draw(Graphics g) {
       radius=getProperties().get("radius");
        Graphics2D g2d = (Graphics2D) g;
        g2d.setColor(this.getColor());
        Ellipse2D.Double circle = new Ellipse2D.Double(this.getPosition().x - radius, this.getPosition().y - radius, radius * 2, radius * 2);
        g2d.draw(circle);
        if (this.getFillColor() != null) {
            g2d.setColor(this.getFillColor());
            g2d.fill(circle);
        }
    }

    @Override
    public String toString() {
        return "Circle,"+ getPosition().x +","+getPosition().y +","+(int)radius+","+getFillColor().getRed()+","+getFillColor().getGreen()+","+getFillColor().getBlue()+","+getColor().getRed()+","+getColor().getGreen()+","+getColor().getBlue();
    }

    @Override
    public Shape fromString(String string) {
       String[] parts = string.split(",");
       int x=Integer.parseInt(parts[1]);
       int y=Integer.parseInt(parts[2]);
       int radius=Integer.parseInt(parts[3]);
       int fillRed=Integer.parseInt(parts[4]);
       int fillGreen=Integer.parseInt(parts[5]);
       int fillBlue=Integer.parseInt(parts[6]);
       int colorRed=Integer.parseInt(parts[7]);
       int colorGreen=Integer.parseInt(parts[8]);
       int colorBlue=Integer.parseInt(parts[9]);
       Color FillColor = new Color(fillRed,fillGreen,fillBlue);
       Color Color=new Color(colorRed,colorGreen,colorBlue);
       Circle circle=new Circle();
       circle.setPosition(new Point(x,y));
       circle.setFillColor(FillColor);
       circle.setColor(Color);
        circle.setProperties(Map.of("radius",(double)radius));
        return circle;
    }
}
