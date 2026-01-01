/* دکمه از نامش معلوم است یک دکمه میسازد که معمولا از ظریق ان یک عمل خاصی
که برایش تعریف میشود انجام میگیرد
دکمه در خالت عادی بدون کد های اضافی به دردی نمیخورد
*/

import javax.swing.*;

public class StepG_JButton {
  public static void main(String[] args){

    JFrame frame = new JFrame();
    frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
    frame.setSize(1000 , 700);
     
    JButton button = new JButton();
    // تعریف دکمه

    JPanel panel = new JPanel();

    panel.add(button);
    frame.add(panel);

    frame.setVisible(true);
  }
}