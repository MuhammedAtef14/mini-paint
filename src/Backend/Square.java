package Backend;

import java.awt.*;
import java.util.Map;

public class Square  extends Rectangle{
    private static int counter=0;
       public Square() {
           super(1);
           this.setWidth(this.getHeight());
       }
       public static int getCount() {
           return counter;
       }
    public static void incrementCounter() {
        counter++;
    }
    public static void resetCounter() {
           counter=0;
    }

    @Override
    public String toString() {
        return "Square,"+(int)getPosition().getX()+","+(int)getPosition().getY()+","+(int)getHeight()+","+getFillColor().getRed()+","+getFillColor().getGreen()+","+getFillColor().getBlue()+","+getColor().getRed()+","+getColor().getGreen()+","+getColor().getBlue();
    }

    @Override
    public Shape fromString(String line) {
        String[] split = line.split(",");
        int x=Integer.parseInt(split[1]);
        int y=Integer.parseInt(split[2]);
        int width=Integer.parseInt(split[3]);
        int fillRed=Integer.parseInt(split[4]);
        int fillGreen=Integer.parseInt(split[5]);
        int fillBlue=Integer.parseInt(split[6]);
        int colorRed=Integer.parseInt(split[7]);
        int colorGreen=Integer.parseInt(split[8]);
        int colorBlue=Integer.parseInt(split[9]);
        Square square=new Square();
        square.setPosition(new Point(x,y));
        Color fillColor=new Color(fillRed,fillGreen,fillBlue);
        Color color=new Color(colorRed,colorGreen,colorBlue);
        square.setFillColor(fillColor);
        square.setColor(color);
        square.setProperties(Map.of(
                "width", (double) width,
                "height", (double) width
        ));
        return square;

    }
}
