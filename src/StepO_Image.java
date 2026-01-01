/* برای اینکه عکس را در صفحه بیاریم باید اول عکس را ایمپورت کرده
بعد ان را در لیبل بزریم تا نمایش داده شود
یادتان باشد که بهتر است لیبل را هم در یک پنل قرار دهیم
*/

import java.awt.*;
import javax.swing.*;

public class StepO_Image {
    public static void main(String[] args) {

        JFrame frame = new JFrame("Image");
        frame.setSize(400, 300);
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.getContentPane().setBackground(Color.BLACK);
        //برای تغییر دادن رنگ بک گراند فریم 

        ImageIcon icon = new ImageIcon("logo.png");
        /* با این کد عکس را ایمپورت میکنیم که در داخل پارانتز اسم عکس رو مینویسیم
        فایل عکس باید داخل پوشه ای باشد که پروژه ها آنجا است
        */
        JLabel label = new JLabel(icon);
        // اضافه کردن عکس به لیبل

        frame.add(label);
        frame.setVisible(true);
    }
}
