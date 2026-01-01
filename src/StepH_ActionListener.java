/* اکشن لیسنر دقیقا چیزی است که باعث میشود یک دکمه کار کند
به عبارتی عملی را برای دکمه تعریف میکند که اگر فشرده شود کاری که میگیم رو انجان بده
 */


import javax.swing.*;
public class StepH_ActionListener {
  public static void main(String[] args){

    JFrame frame = new JFrame();
    frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
    frame.setSize(1000 , 700);

    JPanel panel = new JPanel();

    JButton button = new JButton("click");
    // کلمه داخل پارانتز متن داخل دکمه است
    JTextField input = new JTextField(10);
    JLabel output = new JLabel("");

    /* کدی که در پایین نوشتیم معنی کلیش اینه که
    وقتی دکمه فشار داده شد ، کدی که در داخل این قسمت قرار میگیرد را اجرا کن
     */

    button.addActionListener(e ->{
      String text = input.getText();
      /*اولش یه متغیر به اسم تکست یا هرچیز دیگه ای و با فرمت استرینگ چون متن است تعریف میکنیم
      بعد اینپوت همان اسم تکست فیلد ما است یعنی جایی که میخوایم از ان ورودی بگیریم که کد گت تکست برای همان کار است
      دقت کنید که گت تکست همیشه یم ورودی به شکل استرینگ از کاربر میگیرد
      */
      output.setText(text);
      /* اوت پوت همان لیبل ما است یعنی متنی که میخواهیم در خروجی نمایش داده بشه 
      ست تکست یعنی متغیری رو که داخل پارانتز هست رو در لیبل بزار و در خروجی نشون بده
      کست هم که اسم متغیری است که از ورودی دریافت کردیم
      */
    });
    /*در کلیت کار این کد این است که یک تکستی از ورودی که همان تکست باکس است را بگیر 
    (با قرار دادن مقدار داخل تکست فیلد و فشار دادن دکمخ)
    بعد متنی رو که از ورودی دادیم رو چاپ کن 
    */

/* button.addActionListener(new ActionListener() {
public void actionPerformed(ActionEvent e) {
  // کدی که بعد از کلیک اجرا می‌شود
    }
});
این کد فرم قدیمی اکشن لیسنر هست و به جای ان از کد کوتاه بالا استفاده میکنیم
*/

 panel.add(button);
 panel.add(input);
 panel.add(output);
 // دقت کنید که هر سه المان را داخل یک پنل میزاریم

 frame.add(panel);

 frame.setVisible(true);
  }    
}
