/*تکست فیلد یک باکس برای گرفتن ورودی از کاربر است
تکست فیلد خالی به شکل خوب قابل نمایش نیست و به دردی نمیخورد
بزا باید با کد های اضافه ویژگی هایی برایش تعریف کنیم
*/
import javax.swing.*;

public class StepF_JTextField {
  public static void main(String[] args){

    JFrame frame = new JFrame();
    frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
    frame.setSize(1000 , 700);

    JPanel panel = new JPanel();

    JTextField textField = new JTextField(15);
    /* تکست فیلد رو تعریف میکنیم
    عدد داخل پارانتز تعداد ستون یا همان طول باکسمان است الان که عدد پانوزده را نوشتیم
    یعنی باکس رو به اندازه پانوزده کاراکتر بلند کن . میتوانید عدد را تغییر دهید یا حذف کنید و فرق را بدانید
    */
    panel.add(textField);
    frame.add(panel);

    frame.setVisible(true);
  }    
}
/* توجه داشته باشید که تکست فیلد همیشه ورودی هایش استرینگ هست 
حتی اگر اعداد رو هم وارد کنیم */