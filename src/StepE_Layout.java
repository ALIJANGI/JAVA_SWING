import javax.swing.*;
import java.awt.*;

public class StepE_Layout {
    public static void main(String[] args) {

    JFrame frame = new JFrame("Layout");

    frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
    frame.setSize(1000 , 700);

    frame.setLayout(new FlowLayout());
    /* سووینگ در حالت عادی از بوردر لی اوت استفاده میکنه 
    که ظاهر خوبی نداره و درهم هست ، به جاش این کد رو مینویسیم 
    که فلو لی اوت رو بهش بدیم */
    
    frame.add(new JLabel("ALI"));
    // به جای اینجه لیبل رو جداگانه ساخته و داخل فریم ادد کنیم میتونیم اینجوری هم بنویسیم
    frame.add(new JLabel("HELLO WORLD"));
    frame.add(new JLabel("GOOD EVENING"));
    frame.add(new JLabel("HOW ARE YOU ?"));
    frame.add(new JLabel("DO YOU EVEN CODE ?"));

    frame.setVisible(true);
    }
}
// حالا کد ست لی اوت رو پاک کرده و ران کنید و ببینید چه فرقی میکند
/* از یاد نبرید که درست نیست ما به فریم مستقیما المان هایمان را اضافه کنیم
همیشه المان های خود را در جی پنل اضافه میکنیم 
*/