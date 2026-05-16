/*Write a java program to display the following layout output 

                    North
        west       center      East
                    South
                    */

import java.awt.*;
import javax.swing.*;

public class slip11q2
{
    public static void main(String args[])
    {
        JFrame f = new JFrame("BorderLayout Example");

        f.setLayout(new BorderLayout());

        f.add(new JButton("North"), BorderLayout.NORTH);
        f.add(new JButton("South"), BorderLayout.SOUTH);
        f.add(new JButton("East"), BorderLayout.EAST);
        f.add(new JButton("West"), BorderLayout.WEST);
        f.add(new JButton("Center"), BorderLayout.CENTER);

        f.setSize(500, 400);
        f.setVisible(true);
        f.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
    }
}