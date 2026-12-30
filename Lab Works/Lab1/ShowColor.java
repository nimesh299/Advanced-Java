package Lab1;

import java.awt.event.*;
import javax.swing.*;
import java.awt.Color;
public class ShowColor implements ActionListener{
    JButton b1;
    JPanel panel;
    JFrame frame;
    Color color;
    public void showColor()
    {
        panel = new JPanel();
        panel.setBackground(color);
        
        b1 = new JButton("Change Color");
        b1.addActionListener(this);
        
        panel.add(b1);
        frame = new JFrame("Sample Frame");
        frame.getContentPane().add(panel);
        frame.setSize(500, 500);
        frame.setLocationRelativeTo(null);
        frame.setVisible(true);
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
    }
    public void actionPerformed(ActionEvent e)
    {
        color = JColorChooser.showDialog(frame, "Choose a color", color);
        if(color == null)
            color = Color.LIGHT_GRAY;
        panel.setBackground(color);
    }
    public static void main(String args[])
    {
        ShowColor c = new ShowColor();
        c.showColor();
    }
}