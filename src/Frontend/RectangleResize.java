package Frontend;

import Backend.LineSegment;
import Backend.Shape;

import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.util.Map;

public class RectangleResize extends JDialog {
    private JPanel RectangleResize;
    private JTextField textField1;
    private JTextField textField2;
    private JButton resizeButton;
    private JLabel labelX;
    private JLabel labelY;
    private Shape shape;
    private  JPanel drwaingPanel;
    public RectangleResize(JFrame parent,Shape shape,JPanel panel) {
        super(parent,"Resize Line Segment",true);
        this.shape = shape;
        this.drwaingPanel = panel;
        setTitle("Move Shape");
        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
        setBounds(100, 100, 450, 300);

        // Initialize the panel
        RectangleResize = new JPanel();
        RectangleResize.setLayout(null);  // Using null layout for manual positioning
        setContentPane(RectangleResize);
        setLocationRelativeTo(null);

        // Set size of the panel to ensure components fit
        RectangleResize.setPreferredSize(new Dimension(450, 300));

        // Initialize labels
        labelX = new JLabel("New height:");
        labelX.setBounds(50, 50, 100, 25);  // Position and size
        RectangleResize.add(labelX);

        labelY = new JLabel("New Width:");
        labelY.setBounds(50, 100, 100, 25);  // Position and size
        RectangleResize.add(labelY);

        // Initialize text fields
        textField1 = new JTextField();
        textField1.setBounds(150, 50, 100, 25);  // Position and size
        RectangleResize.add(textField1);

        textField2 = new JTextField();
        textField2.setBounds(150, 100, 100, 25);  // Position and size
        RectangleResize.add(textField2);

        // Initialize move button
        resizeButton = new JButton("Resize Rectangle");
        resizeButton.setBounds(150, 150, 120, 30);  // Position and size
        RectangleResize.add(resizeButton);

        // Add action listener for the button
        resizeButton.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                try {
                    int NewHeight = Integer.parseInt(textField1.getText());
                    int NewWidth = Integer.parseInt(textField2.getText());
                    if (NewWidth < 0 || NewHeight < 0) {
                        JOptionPane.showMessageDialog(null, "Please enter a positive number");
                        return;
                    }
                    shape.resize(Map.of(
                            "width", (double)NewWidth,
                            "height", (double)NewHeight
                    ));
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
