package Frontend;

import Backend.LineSegment;
import Backend.Shape;

import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.util.Map;

public class CircleResize extends JDialog {
    private JPanel CircleResize;
    private JTextField textField1;
    private JButton resizeButton;
    private JLabel labelX;
    private Shape shape;
    private  JPanel drwaingPanel;
    public CircleResize(JFrame parent,Shape shape,JPanel panel) {
        super(parent,"Resize Line Segment",true);
        this.shape = shape;
        this.drwaingPanel = panel;
        setTitle("Move Shape");
        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
        setBounds(100, 100, 450, 300);

        // Initialize the panel
        CircleResize = new JPanel();
        CircleResize.setLayout(null);  // Using null layout for manual positioning
        setContentPane(CircleResize);
        setLocationRelativeTo(null);

        // Set size of the panel to ensure components fit
        CircleResize.setPreferredSize(new Dimension(450, 300));

        // Initialize labels
        labelX = new JLabel("New Radius:");
        labelX.setBounds(50, 50, 100, 25);  // Position and size
        CircleResize.add(labelX);

        // Initialize text fields
        textField1 = new JTextField();
        textField1.setBounds(150, 50, 100, 25);  // Position and size
        CircleResize.add(textField1);

        // Initialize move button
        resizeButton = new JButton("Resize Circle");
        resizeButton.setBounds(150, 150, 120, 30);  // Position and size
        CircleResize.add(resizeButton);

        // Add action listener for the button
        resizeButton.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                try {
                    int newRadius = Integer.parseInt(textField1.getText());
                    if (newRadius < 0) {
                        JOptionPane.showMessageDialog(null, "Please enter a positive number");
                        return;
                    }
                    shape.resize(Map.of("radius", (double)newRadius));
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
