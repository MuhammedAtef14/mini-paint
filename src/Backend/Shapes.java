package Backend;

import java.awt.*;
import java.util.Map;

public interface Shapes {
    public  void draw(java.awt.Graphics canvas);
    public void setProperties(Map<String,Double> properties);
    public  Map<String,Double> getProperties();
    public void setPosition(Point position);
    public Point getPosition();
    public Color getColor();
    public void setColor(Color color);
    public void setFillColor(Color fillColor);
    public Color getFillColor();
    public void resize(Map<String,Double> properties);
}
