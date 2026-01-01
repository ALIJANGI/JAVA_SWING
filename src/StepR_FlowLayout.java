import javax.swing.*;
import java.awt.*;

public class StepR_FlowLayout {
    public static void main(String[] args){
      
        JFrame frame = new JFrame();
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.setSize(1000 , 700);
        
        frame.setLayout(new FlowLayout());
        /* وقتی صفحه کوچک میشود و املن ها بیش از حد فشرده میشوند المان های سمت راست را به پایین می آورد */

        frame.add(new JButton("A"));
        frame.add(new JButton("B"));
        frame.add(new JButton("C"));
        frame.add(new JButton("D"));
        frame.add(new JButton("E"));

        frame.setVisible(true);
    }
}