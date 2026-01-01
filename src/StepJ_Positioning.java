import javax.swing.*;

public class StepJ_Positioning {
    public static void main(String[] args) {

        JFrame frame = new JFrame("Positioning");
        JPanel panel = new JPanel();

        panel.setLayout(null);
        /* کاری که میکند پوزیشنینگ دیفالت تعریف شده برای هر المان را غیر فعال میکند
        که با غیر فعال کردن این مقدار ، خودمان دستی مکان و اندازه یک المان را تعریف میکنیم */

        JButton button = new JButton("Click");
        button.setBounds(50, 40, 120, 30);
        /* کاری که این کد انجام میدهد این است که به ترتیب مجل ایکس ، وای یک المان مثل دکمه
        و طول و عرض آن را مشخص میکند */

        JTextField textField = new JTextField();
        textField.setBounds(50, 90, 200, 30);

        panel.add(button);
        panel.add(textField);

        frame.add(panel);
        frame.setSize(1000 , 700);
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.setVisible(true);
    }
}
