package Frontend;
import Backend.*;
import Backend.Rectangle;
import Backend.Shape;

import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.util.Map;

public class MainWindow extends JFrame {
    private JPanel MainWindow;
    private JComboBox comboBox1;
    private JButton deleteButton;
    private JButton colorizeButton;
    private JButton rectangleButton;
    private JButton squareButton;
    private JButton circleButton;
    private JButton lineSegmentButton;
    private JButton loadButton;
    private JButton saveButton;
    private JButton moveButton;
    private JButton resizeButton;
    private ShapeManager shapeManager;
    private JPanel drawingWindow;
    public MainWindow() {
        shapeManager = new ShapeManager();
        drawingWindow = new JPanel() {
            @Override
            protected void paintComponent(Graphics g) {
                super.paintComponent(g);
                shapeManager.refresh(g);
            }
        };
        drawingWindow.setPreferredSize(new Dimension(800, 300));
        drawingWindow.setBackground(Color.white);
        drawingWindow.setBorder(BorderFactory.createLineBorder(Color.BLACK, 2));
        MainWindow.add(drawingWindow, BorderLayout.CENTER);
        setTitle("Vector Drawing Application");
        setDefaultCloseOperation(EXIT_ON_CLOSE);
        setSize(new Dimension(1000, 500));
        setContentPane(MainWindow);
        setLocationRelativeTo(null);
        setVisible(true);
        circleButton.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                try {
                    Circle circle = new Circle();


                    String xInput = JOptionPane.showInputDialog("Enter x:");
                    if (xInput == null) return;
                    double x = Double.parseDouble(xInput);

                    String yInput = JOptionPane.showInputDialog("Enter y:");
                    if (yInput == null) return;
                    double y = Double.parseDouble(yInput);


                    Point point = new Point((int)x, (int)y);
                    circle.setPosition(point);


                    String radiusInput = JOptionPane.showInputDialog("Enter radius:");
                    if (radiusInput == null) return;
                    double radius = Double.parseDouble(radiusInput);


                    circle.setProperties(Map.of("radius", radius));


                    Circle.incrementCounter();
                    comboBox1.addItem("Circle " + Circle.getCount());
                    shapeManager.addShape(circle);
                    drawingWindow.repaint();

                } catch (NumberFormatException ex) {

                    JOptionPane.showMessageDialog(MainWindow, "Invalid Input. Please enter valid numbers.", "Input Error", JOptionPane.WARNING_MESSAGE);
                }


            }
        });

        lineSegmentButton.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                try {
                    LineSegment lineSegment = new LineSegment();


                    String x1Input = JOptionPane.showInputDialog("Enter x1:");
                    if (x1Input == null) return;
                    double x1 = Double.parseDouble(x1Input);



                    String y1Input = JOptionPane.showInputDialog("Enter y1:");
                    if (y1Input == null) return;
                    double y1 = Double.parseDouble(y1Input);


                    String x2Input = JOptionPane.showInputDialog("Enter x2:");
                    if (x2Input == null) return;
                    double x2 = Double.parseDouble(x2Input);


                    String y2Input = JOptionPane.showInputDialog("Enter y2:");
                    if (y2Input == null) return;
                    double y2 = Double.parseDouble(y2Input);


                    Point point = new Point((int)x1, (int)y1);
                    lineSegment.setPosition(point);


                    lineSegment.setProperties(Map.of(
                            "x2", (double)x2,
                            "y2", (double)y2
                    ));

                   if(x1<0||y1<0||x2<0||y2<0) {
                       JOptionPane.showMessageDialog(MainWindow, "Negative inputs are invalid.", "Input Error", JOptionPane.WARNING_MESSAGE);
                       return;

                   }
                    LineSegment.incrementCounter();
                    comboBox1.addItem("Line Segment " + LineSegment.getCount());
                    shapeManager.addShape(lineSegment);
                    drawingWindow.repaint();

                } catch (NumberFormatException ex) {

                    JOptionPane.showMessageDialog(MainWindow, "Invalid Input. Please enter valid numbers.", "Input Error", JOptionPane.WARNING_MESSAGE);
                }

            }
        });
        squareButton.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                try {
                    Square square = new Square();


                    String xInput = JOptionPane.showInputDialog("Enter x:");
                    if (xInput == null) return;
                    double x1 = Double.parseDouble(xInput);


                    String yInput = JOptionPane.showInputDialog("Enter y:");
                    if (yInput == null) return;
                   double y1 = Double.parseDouble(yInput);


                    String heightInput = JOptionPane.showInputDialog("Enter height:");
                    if (heightInput == null) return;
                   double height = Double.parseDouble(heightInput);

                    // Set the position and properties of the square
                    Point point = new Point((int)x1, (int)y1);
                    square.setPosition(point);
                    square.setProperties(Map.of(
                            "width", (double) height,
                            "height", (double) height
                    ));
                    if(x1<0||y1<0||height<0) {
                        JOptionPane.showMessageDialog(MainWindow, "Negative inputs are invalid.", "Input Error", JOptionPane.WARNING_MESSAGE);
                        return;
                    }

                    Square.incrementCounter();
                    comboBox1.addItem("Square " + Square.getCount());
                    shapeManager.addShape(square);
                    drawingWindow.repaint();

                } catch (NumberFormatException ex) {

                    JOptionPane.showMessageDialog(MainWindow, "Invalid Input. Please enter valid numbers.", "Input Error", JOptionPane.WARNING_MESSAGE);
                }

            }
            });
        rectangleButton.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                try {
                    Rectangle rectangle = new Rectangle();
                    String xInput = JOptionPane.showInputDialog("Enter x:");
                    if (xInput == null) return;
                    double x1 = Double.parseDouble(xInput);
                    String yInput = JOptionPane.showInputDialog("Enter y:");
                    if (yInput == null) return;
                    double y1 = Double.parseDouble(yInput);
                    String widthInput = JOptionPane.showInputDialog("Enter width:");
                    if (widthInput == null) return;
                    double width = Double.parseDouble(widthInput);
                    String heightInput = JOptionPane.showInputDialog("Enter height:");
                    if (heightInput == null) return;
                    double height = Double.parseDouble(heightInput);
                    Point point = new Point((int)x1, (int)y1);
                    rectangle.setPosition(point);
                    rectangle.setProperties(Map.of(
                            "width", (double) width,
                            "height", (double) height
                    ));
                    if(x1<0||y1<0||height<0||width<0) {
                        JOptionPane.showMessageDialog(MainWindow, "Negative inputs are invalid.", "Input Error", JOptionPane.WARNING_MESSAGE);
                        return;
                    }
                    Rectangle.incrementCounter();
                    comboBox1.addItem("Rectangle " + Rectangle.getCount());
                    shapeManager.addShape(rectangle);
                    drawingWindow.repaint();

                } catch (NumberFormatException ex) {

                    JOptionPane.showMessageDialog(MainWindow, "Invalid Input. Please enter valid numbers.", "Input Error", JOptionPane.WARNING_MESSAGE);
                }

            }
            });

        deleteButton.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                int selectedIndex = comboBox1.getSelectedIndex();
                if (selectedIndex < 0 || selectedIndex >= shapeManager.getShapes().size()) {
                    JOptionPane.showMessageDialog(MainWindow, "Please select a shape to colorize", "No Shape Selected", JOptionPane.WARNING_MESSAGE);
                    return;
                }
                Shape selectedShape = shapeManager.getShapes().get(selectedIndex);
                shapeManager.removeShape(selectedShape);
                comboBox1.removeItemAt(selectedIndex);
               MainWindow.repaint();
            }
        });
        colorizeButton.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                // Ensure a shape is selected in the dropdown
                int selectedIndex = comboBox1.getSelectedIndex();
                if (selectedIndex < 0 || selectedIndex >= shapeManager.getShapes().size()) {
                    JOptionPane.showMessageDialog(MainWindow, "Please select a shape to colorize", "No Shape Selected", JOptionPane.WARNING_MESSAGE);
                    return;
                }
                Shape selectedShape = shapeManager.getShapes().get(selectedIndex);
                if (selectedShape instanceof LineSegment) {
                    Color chosenColor = JColorChooser.showDialog(MainWindow, "Choose Line Color", selectedShape.getColor());
                    if (chosenColor != null) {
                        selectedShape.setColor(chosenColor);
                        JOptionPane.showMessageDialog(MainWindow, "Line color updated successfully.", "Color Updated", JOptionPane.INFORMATION_MESSAGE);
                    }
                } else {
                    Object[] options = {"Outline Color", "Fill Color"};
                    int choice = JOptionPane.showOptionDialog(
                            MainWindow,
                            "Do you want to colorize the outline or the fill?",
                            "Choose Color Type",
                            JOptionPane.YES_NO_OPTION,
                            JOptionPane.QUESTION_MESSAGE,
                            null,
                            options,
                            options[0]
                    );
                    if (choice == 0) {
                        Color chosenColor = JColorChooser.showDialog(MainWindow, "Choose Outline Color", selectedShape.getColor());
                        if (chosenColor != null) {
                            selectedShape.setColor(chosenColor);
                            JOptionPane.showMessageDialog(MainWindow, "Outline color updated successfully.", "Color Updated", JOptionPane.INFORMATION_MESSAGE);
                        }
                    }
                    else if (choice == 1) {
                        Color chosenColor = JColorChooser.showDialog(MainWindow, "Choose Fill Color", selectedShape.getFillColor());
                        if (chosenColor != null) {
                            selectedShape.setFillColor(chosenColor);
                            JOptionPane.showMessageDialog(MainWindow, "Fill color updated successfully.", "Color Updated", JOptionPane.INFORMATION_MESSAGE);
                        }
                    }
                }
                drawingWindow.repaint();
            }
        });


        saveButton.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                if(comboBox1.getSelectedItem()!=null)
                shapeManager.saveShapes( null);
                else
                    JOptionPane.showMessageDialog(MainWindow, "No shape exist.", "Error", JOptionPane.INFORMATION_MESSAGE);
            }
        });
        loadButton.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                shapeManager.loadShapes(null);
                comboBox1.removeAllItems();
                for(Shape shape : shapeManager.getShapes()) {
                    if(shape instanceof LineSegment) {
                        LineSegment.incrementCounter();
                        comboBox1.addItem("LineSegment " + LineSegment.getCount());
                    }
                    else if(shape instanceof Square) {
                        Square.incrementCounter();
                        comboBox1.addItem("Square " + Square.getCount());
                    }
                    else if(shape instanceof Rectangle) {
                        Rectangle.incrementCounter();
                        comboBox1.addItem("Rectangle " + Rectangle.getCount());
                    }
                    else if(shape instanceof Circle) {
                        Circle.incrementCounter();
                        comboBox1.addItem("Circle " + Circle.getCount());
                    }
                }
                MainWindow.repaint();
            }
        });
        moveButton.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                int selectedIndex = comboBox1.getSelectedIndex();
                if (selectedIndex < 0 || selectedIndex >= shapeManager.getShapes().size()) {
                    JOptionPane.showMessageDialog(MainWindow, "Please select a shape to Move", "No Shape Selected", JOptionPane.WARNING_MESSAGE);
                    return;
                }
                Shape selectedShape = shapeManager.getShapes().get(selectedIndex);
                MoveShape moveShape = new MoveShape(MainWindow.this,selectedShape,drawingWindow);
               //moveShape.setVisible(true);
            }
        });
        resizeButton.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                int selectedIndex = comboBox1.getSelectedIndex();
                if (selectedIndex < 0 || selectedIndex >= shapeManager.getShapes().size()) {
                    JOptionPane.showMessageDialog(MainWindow, "Please select a shape to Resize", "No Shape Selected", JOptionPane.WARNING_MESSAGE);
                    return;
                }
                Shape selectedShape = shapeManager.getShapes().get(selectedIndex);
                if(selectedShape instanceof LineSegment) {
                     new LineResize(MainWindow.this,selectedShape,drawingWindow);
                }
                else if(selectedShape instanceof Circle)
                {
                    new CircleResize(MainWindow.this,selectedShape,drawingWindow);
                }
                else if(selectedShape instanceof Square)
                {
                    new SquareResize(MainWindow.this,selectedShape,drawingWindow);
                }
                else if(selectedShape instanceof Rectangle)
                {
                    new RectangleResize(MainWindow.this,selectedShape,drawingWindow);
                }
            }
        });
    }

}


