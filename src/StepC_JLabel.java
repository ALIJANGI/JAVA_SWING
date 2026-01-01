/*جی لیبل برای نمایش دادن متن روی صفحه است*/

import javax.swing.*;

public class StepC_JLabel {
    public static void main(String[] args){

        JFrame frame = new JFrame();
        frame.setSize(1000 , 700);
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.setTitle("JLabel");

        JPanel panel = new JPanel();

        JLabel label = new JLabel("HELLO WORLD");
        /*اول لیبل را تعریف میکنیم
        و متن دلخواه خود را داخل پارانتز مینویسیم
        */
       panel.add(label);
       /*همانطور که قبلا گفتیم باید المان های خود را داخل پنل تعریف کنیم*/
       frame.add(panel);
       /*بعدا پنل خود را داخل فریم قرار دهیم */
       
       frame.setVisible(true);
    }
}
// حالا شما یم متن نمایش دادین