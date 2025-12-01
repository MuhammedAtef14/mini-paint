package Frontend;

import Backend.LineSegment;
import Backend.Shape;

import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.util.Map;

public class MoveShape extends JDialog {
    private JPanel MoveShape;
    private JTextField textField1;
    private JTextField textField2;
    private JButton moveShapeButton;
    private JLabel labelX;
    private JLabel labelY;
    private Shape shape;
    private  JPanel drwaingPanel;
    public MoveShape(JFrame parent,Shape shape,JPanel panel) {
        super(parent,"Move Shape",true);
        this.shape = shape;
        this.drwaingPanel = panel;
        setTitle("Move Shape");
        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
        setBounds(100, 100, 450, 300);

        // Initialize the panel
        MoveShape = new JPanel();
        MoveShape.setLayout(null);  // Using null layout for manual positioning
        setContentPane(MoveShape);
        setLocationRelativeTo(null);

        // Set size of the panel to ensure components fit
        MoveShape.setPreferredSize(new Dimension(450, 300));

        // Initialize labels
        labelX = new JLabel("New X:");
        labelX.setBounds(50, 50, 100, 25);  // Position and size
        MoveShape.add(labelX);

        labelY = new JLabel("New Y:");
        labelY.setBounds(50, 100, 100, 25);  // Position and size
        MoveShape.add(labelY);

        // Initialize text fields
        textField1 = new JTextField();
        textField1.setBounds(150, 50, 100, 25);  // Position and size
        MoveShape.add(textField1);

        textField2 = new JTextField();
        textField2.setBounds(150, 100, 100, 25);  // Position and size
        MoveShape.add(textField2);

        // Initialize move button
        moveShapeButton = new JButton("Move Shape");
        moveShapeButton.setBounds(150, 150, 120, 30);  // Position and size
        MoveShape.add(moveShapeButton);

        // Add action listener for the button
        moveShapeButton.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                try {
                    int NewX = Integer.parseInt(textField1.getText());
                    int NewY = Integer.parseInt(textField2.getText());
                    if (NewY < 0 || NewX < 0) {
                        JOptionPane.showMessageDialog(null, "Please enter a positive number");
                        return;
                    }
                    if(shape instanceof LineSegment)
                    {
                        shape.setProperties(Map.of(
                                "x2", (double)((LineSegment) shape).getX2()+(NewX-(double)((LineSegment) shape).getPosition().getX()),
                                "y2", (double)((LineSegment) shape).getY2()+(NewX-(double)((LineSegment) shape).getPosition().getY())
                        ));
                    }
                    shape.setPosition(new Point(NewX, NewY));
                    drwaingPanel.repaint();
                    dispose();
                } catch (Exception ex) {
                    JOptionPane.showMessageDialog(null, "Invalid Inputs, please enter numbers");
                }
            }
        });

        // Pack the dialog to fit all components
        pack();  // This adjusts the window size to fit its content

        // Make the dialog visible after all components are added
        setVisible(true);
    }
}
