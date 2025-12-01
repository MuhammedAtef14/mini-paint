package Backend;

import java.awt.*;
import java.io.Serializable;
import java.util.Map;

public abstract class Shape implements Shapes {
    private  double x;
    private  double y;
    private Color color;
    private Color fillColor;
    private Map<String,Double>properties;
    public Shape() {
        this.color = Color.BLACK;
        this.fillColor = Color.BLACK;

    }
    @Override
    public void setPosition(Point position)
    {
        this.x = position.x;
        this.y = position.y;
    }
    @Override
    public Point getPosition()
    {
        return new Point((int)x,(int)y);
    }
    @Override
    public void setColor(Color color)
    {
        this.color = color;
    }
    @Override
    public Color getColor()
    {
        return color;
    }
    @Override
    public void setFillColor(Color color)
    {
        this.fillColor = color;
    }
    @Override
    public Color getFillColor()
    {
        return fillColor;
    }
    @Override
    public void setProperties(Map<String,Double>properties)
    {
       this.properties = properties;
    }

    @Override
    public  Map<String,Double> getProperties()
    {
        return properties;
    }
    public abstract void draw(java.awt.Graphics canvas);
    public abstract Shape fromString(String line);

    @Override
    public void resize(Map<String, Double> properties) {
        setProperties(properties);
    }
}
