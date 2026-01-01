/* بوردر همان هاشیه کناری یک باکس یا متن است */

import javax.swing.*;
import javax.swing.border.*;
// برای بوردر بازمه
import java.awt.*;

public class StepK_JBorder {
    public static void main(String[] args) {

        JFrame frame = new JFrame("Border");
        JPanel panel = new JPanel();

        panel.setBorder(new TitledBorder(new LineBorder(Color.BLUE, 2 , false),"User Info"));
        /* این کد برای تعریف بوردر برای یک المان است . ما دو نوع بوردر داریم
        اولی تایتل بوردر است که نوشتیم و فقط داری یک متن در پارانتز است . اگر قسمت لاین بوردر را حذف کرده
        و فقط قسمت تایتل برودر و متن داخلش را نگه دارین مشاهده خواهید کرد
        تایتل بوردر دارای قابلیت تعریف ویژگی مقل رنگ و ضخامت و گرد بود و ... نیست
        ولی بالای صفحه یک متن دارد
        اما لاین بوردر ، یک بوردر ساده است فقط خط است و متن ندارد
        اما دارای ویژگی هایی مثل تعیین رنگ ، تعیین ضخامت و گرد بودن یا نبودن است
        دقت کنید اگر متغیر فالز رو به ترو برگردانیم گوشه های بوردر گرد میشود
        اینجا هر دو بوردر ترکیب شده تا هم دارای متن باشد هم دارای ویژگی های ظاهری
        */

        panel.add(new JLabel("Name"));

        frame.add(panel);
        frame.setSize(1000 , 700);
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.setVisible(true);
    }
}
