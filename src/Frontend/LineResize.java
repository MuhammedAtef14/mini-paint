package Frontend;

import Backend.LineSegment;
import Backend.Shape;

import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.util.Map;

public class LineResize extends JDialog {
    private JPanel LineResize;
    private JTextField textField1;
    private JTextField textField2;
    private JButton resizeButton;
    private JLabel labelX;
    private JLabel labelY;
    private Shape shape;
    private  JPanel drwaingPanel;
    public LineResize(JFrame parent,Shape shape,JPanel panel) {
        super(parent,"Resize Line Segment",true);
        this.shape = shape;
        this.drwaingPanel = panel;
        setTitle("Move Shape");
        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
        setBounds(100, 100, 450, 300);

        // Initialize the panel
        LineResize = new JPanel();
        LineResize.setLayout(null);  // Using null layout for manual positioning
        setContentPane(LineResize);
        setLocationRelativeTo(null);

        // Set size of the panel to ensure components fit
        LineResize.setPreferredSize(new Dimension(450, 300));

        // Initialize labels
        labelX = new JLabel("New X2:");
        labelX.setBounds(50, 50, 100, 25);  // Position and size
        LineResize.add(labelX);

        labelY = new JLabel("New Y2:");
        labelY.setBounds(50, 100, 100, 25);  // Position and size
        LineResize.add(labelY);

        // Initialize text fields
        textField1 = new JTextField();
        textField1.setBounds(150, 50, 100, 25);  // Position and size
       LineResize.add(textField1);

        textField2 = new JTextField();
        textField2.setBounds(150, 100, 100, 25);  // Position and size
        LineResize.add(textField2);

        // Initialize move button
       resizeButton = new JButton("Resize Line");
       resizeButton.setBounds(150, 150, 120, 30);  // Position and size
        LineResize.add(resizeButton);

        // Add action listener for the button
        resizeButton.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                try {
                    int NewX = Integer.parseInt(textField1.getText());
                    int NewY = Integer.parseInt(textField2.getText());
                    if (NewY < 0 || NewX < 0) {
                        JOptionPane.showMessageDialog(null, "Please enter a positive number");
                        return;
                    }
                    shape.resize(Map.of(
                            "x2", (double)NewX,
                            "y2", (double)NewY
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
