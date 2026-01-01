import javax.swing.*;
import java.awt.*;

public class StepT_JLayerdPane{
    public static void main(String[] args){

        JFrame frame = new JFrame();
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.setSize(1000 , 700);

        JLayeredPane pane = new JLayeredPane();
        pane.setPreferredSize(new Dimension(400, 300));
        /* برای این است که اولویت صفحه هارا در فریم از نظر محور ایکس تعیین کنیم 
        هر اسمی اولویت مخصوص خود را دارد که به ترتیب از بالاترین به پایین ترین
        DEFAULT_LAYER
        PALETTE_LAYER
        MODAL_LAYER
        POPUP_LAYER
        DRAG_LAYER
        پایین نوشته شده است
        */

        JLabel back = new JLabel();
        back.setOpaque(true);
        back.setBackground(Color.BLUE);
        back.setBounds(0, 0, 400, 300);

        JLabel front = new JLabel("ON TOP");
        front.setBounds(100, 100, 400, 300);
        front.setOpaque(true);
        front.setBackground(Color.RED);

        pane.add(back, JLayeredPane.DEFAULT_LAYER);
        pane.add(front, JLayeredPane.PALETTE_LAYER);
        // اولویت بندی ها در این قسمت است

  frame.add(pane);
  frame.setVisible(true);
  }
}