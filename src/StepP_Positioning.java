import javax.swing.*;
import java.awt.*;

public class StepP_Positioning {
    public static void main(String[] args) {

        JFrame frame = new JFrame();
        frame.setSize(1000 , 700);
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);

        JPanel panel = new JPanel();

        JLabel label = new JLabel("HELLO");
        panel.add(label);
        label.setPreferredSize(new Dimension(300 , 400));
        /* برای اینکه یک سایز مشخص برای لیبل تعریف بکنیم
        لیبل در حالت عادی سایزش به اندازه ی محتوای داخلش هست
        با این کار یک سایز مشخص بهش میدهیم
        */
        label.setHorizontalAlignment(SwingConstants.LEFT);
        /* برای اینکه مشخص کنیم محتوای داخل لیبل در چپ ان یا راست ان یا وسط ان قرار بگیرد یا همان محور افقی . که به صورت
        .LEFT .CENTER .RIGHT است */
        label.setVerticalAlignment(SwingConstants.TOP);
        /* اینم برای محور عمود است که به صورت
        .TOP . CENTER .BOTTOM است */
        label.setOpaque(true);
        /* برای اینکه به لیبل بک گراند بدهیم باید این کد را نوشته و فعال کنیم تا رنگ اپلای شود */
        label.setBackground(Color.green);
        // برای بک گراند لیبل
        frame.add(panel);
        frame.setVisible(true);
    }
}
