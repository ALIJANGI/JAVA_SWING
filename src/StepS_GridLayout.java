import javax.swing.*;
import java.awt.*;

public class StepS_GridLayout {
   public static void main(String[] args){
     
      JFrame frame = new JFrame();
      frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
      frame.setSize(1000 , 700);

      frame.setLayout(new GridLayout(3 , 3 , 10 , 10));
      /* گرید لی اوت برای درست کردن خانه هایی با اندازه های مساوی است 
      اولین مقدار در پارنتز سطر و دومی ستون و سومی فاصله بین ستون ها و چهارمی فاصله بین سطر ها است
      */

      frame.add(new JButton("1"));
      frame.add(new JButton("2"));
      frame.add(new JButton("3"));
      frame.add(new JButton("4"));
      frame.add(new JButton("5"));
      frame.add(new JButton("6"));

      frame.setVisible(true);
   }    
}
