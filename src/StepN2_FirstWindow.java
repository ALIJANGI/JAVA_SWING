/* این کد مربوط به کد قبلی است که همان صفحه و دکمه است */
import javax.swing.*;

class StepN2_FirstWindow extends JFrame {
/* این کد را وقتی مینویسیم که میخواهیم این کلاس را در جای دیگری فراخوانی کنیم  
*/

   StepN2_FirstWindow(){
/* اسم فایل را نوشته و همه المان های خود را داخل آن تعریف میکنیم 
*/
   
   JButton button = new JButton("open");
   button.addActionListener(e -> new StepN3_SecondWindow());
   /* یعنی هروقت عمل زدن دکمه انجام شد پنجره ای که نوشتیم رو باز کن */
   
   add(button);
   /* همان frame.add(button)
   اینجا به جای فریم یا کلمه نمینویسیم یا به جای فریم
   مینویسیم this
   */
  button.setFocusPainted(false);
  //ازاد کردن کادر دور دکمه
   setSize(1000 , 700);
  setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
  setLocationRelativeTo(null);
  // سنترلایز کردن صفحه
  setVisible(true);
  /* دلیل اینکه قبل این المان ها اسم فریم رو نزاشتیم اینه که گفتیم وقتی تو این فرمت کد رو مینویسیم
  به جای همه اسم ها کلمه (this) رو میزاریم 
  و اگر نزاشتیم هم اوکی هست
  */
   }
}
