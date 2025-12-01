package Backend;

import javax.swing.text.Segment;
import java.awt.*;
import java.util.Map;

public class LineSegment extends Shape {
    private double x2,y2;
    private static int counter = 0;
    public LineSegment() {
        super();
    }
    public static int getCount() {
        return counter;
    }
    public static void incrementCounter() {
        counter++;
    }
   public static void resetCounter() {
        counter = 0;
   }
   @Override
    public void draw(java.awt.Graphics canvas)
    {
        double x1=this.getPosition().x;
        double y1=this.getPosition().y;
        x2=getProperties().get("x2");
        y2=getProperties().get("y2");
        canvas.setColor(this.getColor());
        canvas.drawLine((int)x1,(int)y1,(int)x2,(int)y2);
    }

    public double getX2() {
        return x2;
    }

    public void setX2(double x2) {
        this.x2 = x2;
    }

    public double getY2() {
        return y2;
    }

    public void setY2(double y2) {
        this.y2 = y2;
    }

    @Override
    public String toString() {
        return "LineSegment,"+getPosition().x+","+getPosition().y+","+(int)x2+","+(int)y2+","+getColor().getRGB();
    }

    @Override
    public Shape fromString(String line) {
        String[] parts = line.split(",");
        int x1=Integer.parseInt(parts[1]);
        int y1=Integer.parseInt(parts[2]);
        int x2=Integer.parseInt(parts[3]);
        int y2=Integer.parseInt(parts[4]);
        Color color=Color.decode(parts[5]);
        LineSegment lineSegment=new LineSegment();
        lineSegment.setPosition(new Point(x1,y1));
        lineSegment.setColor(color);
        lineSegment.setProperties(Map.of(
                "x2", (double)x2,
                "y2", (double)y2
        ));
        return lineSegment;
    }
}
