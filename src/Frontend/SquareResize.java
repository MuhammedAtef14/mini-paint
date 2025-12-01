package Frontend;

import Backend.LineSegment;
import Backend.Shape;

import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.util.Map;

public class SquareResize extends JDialog {
    private JPanel SquareResize;
    private JTextField textField1;
    private JTextField textField2;
    private JButton resizeButton;
    private JLabel labelX;
    private JLabel labelY;
    private Shape shape;
    private  JPanel drwaingPanel;
    public SquareResize(JFrame parent,Shape shape,JPanel panel) {
        super(parent,"Resize Line Segment",true);
        this.shape = shape;
        this.drwaingPanel = panel;
        setTitle("Move Shape");
        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
        setBounds(100, 100, 450, 300);

        // Initialize the panel
        SquareResize = new JPanel();
        SquareResize.setLayout(null);  // Using null layout for manual positioning
        setContentPane(SquareResize);
        setLocationRelativeTo(null);

        // Set size of the panel to ensure components fit
        SquareResize.setPreferredSize(new Dimension(450, 300));

        // Initialize labels
        labelX = new JLabel("New height:");
        labelX.setBounds(50, 50, 100, 25);  // Position and size
        SquareResize.add(labelX);



        // Initialize text fields
        textField1 = new JTextField();
        textField1.setBounds(150, 50, 100, 25);  // Position and size
        SquareResize.add(textField1);


        // Initialize move button
        resizeButton = new JButton("Resize Square");
        resizeButton.setBounds(150, 150, 120, 30);  // Position and size
        SquareResize.add(resizeButton);

        // Add action listener for the button
        resizeButton.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                try {
                    int NewHeight = Integer.parseInt(textField1.getText());
                    if (NewHeight < 0) {
                        JOptionPane.showMessageDialog(null, "Please enter a positive number");
                        return;
                    }
                    shape.resize(Map.of(
                            "width", (double)NewHeight ,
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
