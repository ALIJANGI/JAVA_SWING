import java.awt.*;
import javax.swing.*;

public class StepQ_BorderLayout {
    public static void main(String[] args){
     
        JFrame frame = new JFrame();
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.setSize(1000 , 700);

        JLabel label = new JLabel("HELLO");
        label.setOpaque(true);
        label.setBackground(Color.RED);
        label.setPreferredSize(new Dimension(1000 , 150));

        JLabel label2 = new JLabel("HELLO");
        label2.setOpaque(true);
        label2.setBackground(Color.green);
        label2.setPreferredSize(new Dimension(100 , 700));
        
        frame.add(label , BorderLayout.NORTH);
        /* برای اینکه المان هایمان را به جهات مختلف فریم بچسبانیم که به صورت
        .NORTH .SOUTH . EAST .WEST .CENTER است */
        frame.add(label2 , BorderLayout.EAST);

        frame.setVisible(true);
    }
}
