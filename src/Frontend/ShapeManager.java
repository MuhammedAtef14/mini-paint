package Frontend;
import Backend.*;
import Backend.Rectangle;
import Backend.Shape;

import javax.swing.*;
import java.awt.*;
import java.io.*;
import java.util.ArrayList;

public class ShapeManager implements DrawingEngine {
    private ArrayList<Shape> shapes;
    public ShapeManager() {
        shapes = new ArrayList<>();
    }
    public void addShape(Shape shape) {
        shapes.add(shape);
    }
    public void saveShapes(JFrame parentFrame) {
        JFileChooser fileChooser = new JFileChooser();
        fileChooser.setDialogTitle("Save Shapes");
        int selected = fileChooser.showSaveDialog(parentFrame);
        if (selected == JFileChooser.APPROVE_OPTION) {
            File file = fileChooser.getSelectedFile();
        try(BufferedWriter writer= new BufferedWriter(new FileWriter(file)))
        {
            for(Shape shape: shapes)
            {
                writer.write(shape.toString());
                writer.newLine();
            }
            JOptionPane.showMessageDialog(parentFrame, "Shapes saved to " ,"success",JOptionPane.INFORMATION_MESSAGE);
        }
        catch (IOException e)
        {
            JOptionPane.showMessageDialog(parentFrame, "Error saving shapes"+e.getMessage(),"Error",JOptionPane.ERROR_MESSAGE);
        }
        }
    }
    public void loadShapes(JFrame parentFrame) {
        JFileChooser fileChooser = new JFileChooser();
        fileChooser.setDialogTitle("Load Shapes");
        int selected = fileChooser.showOpenDialog(parentFrame);
        if (selected == JFileChooser.APPROVE_OPTION) {
            File file = fileChooser.getSelectedFile();
            try(BufferedReader reader=new BufferedReader(new FileReader(file)))
            {
              shapes.clear();
              Square.resetCounter();
              Rectangle.resetCounter();
              Circle.ResetCounter();
              LineSegment.resetCounter();
              String line;
              while((line= reader.readLine())!=null)
              {
                  Shape shape;
                 String[] parts = line.split(",");
                 String name = parts[0];
                 switch (name)
                 {
                     case "Circle":
                         shape=new Circle().fromString(line);
                         break;
                         case "Rectangle":
                             shape=new Rectangle().fromString(line);
                             break;
                             case "Square":
                                 shape=new Square().fromString(line);
                                 break;
                                 case "LineSegment":
                                     shape=new LineSegment().fromString(line);
                                     break;
                                     default:
                                         throw new IllegalArgumentException("Invalid shape: "+line);


                 }

                 shapes.add(shape);
              }
              JOptionPane.showMessageDialog(parentFrame, "Shapes loaded successfully! " ,"success",JOptionPane.INFORMATION_MESSAGE);
            } catch (Exception e) {
                JOptionPane.showMessageDialog(parentFrame, "Error loading shapes"+e.getMessage(),"Error",JOptionPane.ERROR_MESSAGE);
            }
        }
    }
    @Override

    public void removeShape(Shape shape) {
         shapes.remove(shape);
    }

    @Override
    public ArrayList<Shape> getShapes() {
        return shapes;
    }

    @Override
    public void refresh(Graphics canvas) {
        for (Shape shape : shapes) {
            shape.draw(canvas);
        }
    }
}
