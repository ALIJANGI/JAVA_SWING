/*حالا میخواهیم به لیبل خود استایل بدهیم و خوشگل تر کنیم*/

import java.awt.Color;
//برای تعریف رنگ ها نیاز است
import java.awt.Font;

import javax.swing.*;

public class StepD_Style {
    public static void main(String[] args){

        JFrame frame = new JFrame();
        frame.setSize(1000 , 700);
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.setTitle("JLabel");

        JPanel panel = new JPanel();
        panel.setBackground(Color.green);
        /* برای اینکه بک گراند پنل رو رنگی کنیم
        دقت کنید با این کار بک گراند فقط پنل رنگی میشود نه کل فریم
        یعنی اگر پنل را با سایز دهی محدود به ناحیه ای بکنیم
        فقط ناحیه مربوط به پنل رنگی خواهد بود
        اگر بخواهیم کل فریم را رنگی بکنیم بایداین کد را برای فریم تعریف بکنیم */

        JLabel label = new JLabel("HELLO WORLD");
        label.setFont(new Font("Arial" , Font.BOLD , 24));
        /* برای دادن فونت و اندازه به متن است 
        اولین اسمی که بعد از فونت داخل پارانتز مینویسیم اسم فونت ما هست
        دومی نوع فونت یعنی بولد و ایتالیک و .. است
        سومی اندازه و بزرگی متن است 
        */
        label.setForeground(Color.blue);
        /* برای دادن رنگ به متن است . هررنگی بعد از کالر تعریف کنیم آن رنگ به متن داده میشود */
        /* label.setForeground(new Color(x , y , z)) 
        این کد هم برای اینجاد یک رنگ جدید است . میتوان برای ایکس و وای و زد مقادیری بین 0 تا 255 را تعریف کرد 
        که همان رنگ های ار جی بی هستن . همچنین میتوان رنگ های هگزا هم خودش داخل پارانتز تعریف کرد مثل
        label.setForeground(new Color(0*0F0F0F))
        */

       panel.add(label);
       frame.add(panel);
       
       frame.setVisible(true);
    }
}