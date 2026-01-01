import javax.swing.*;

public class StepI_SimpleProject {
    public static void main(String[] args){

        JFrame frame = new JFrame();
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.setSize(1000 , 700);

        JPanel panel = new JPanel();
        JButton button = new JButton("click");
        JTextField input = new JTextField(15);
        JLabel result = new JLabel();

        button.addActionListener(e -> {
          int number = Integer.parseInt(input.getText());
          /* کاری که این خط کد اینه که یک متغیر به اسم نامبر و نوع اینت تعریف میکنه
          بعد میگه مثل قبل با اینپوت و گت تکست یدونه استرینگ از کاربر بگیر
          بعد با کد اینتیجر که قبل پارانتز نوشتیم این استرینگ رو به یم عدد اینت تبدیل میکنه
          و اگر مقدار وارد شده قابل تغییر نباشد مثلا یک یک متن باشد ، ارور میدهد
          همچنین به جای اینت میتوان فلوت و دابل و ... هم گرفت مثلا
          long number = Long.parseLong(input.getText()) */

          int fact = 1 ;
          for (int i = 1 ; i <= number ; ++i)
            fact *= i  ;

          result.setText("factorial is" + " " + fact);
          //رو داره system.out.print() حکم
        });
        
        panel.add(result);
        panel.add(input);
        panel.add(button);
        //دقت کنید در اینجور نمایش ترتیب چینش در ظاهر خروجی فرق میکند

        frame.add(panel);

        frame.setVisible(true);
    }
}
