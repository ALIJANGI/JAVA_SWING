import javax.swing.*;

public class StepM_Array{
  
  static int[] array = new int[10] ;
  static int count = 0 ;
  /* در اینحا داریم یک ارایه و یک متغیر تعرییف میکنیم
  دلیل اینکه خارج از پابلیک مین تعریف میکنیم اینه که 
  میخوایم کد هایی بسازیم که همه جا قابل دسترس باشن
  برای همین است که از کد استاتیک قبل تعریف متغیر ها استفاده شده
  اگر داخل مین تعریف میکردیم فقط داخل ان قابل دسترس بود */
  public static void main(String[] args){
      
    JFrame frame = new JFrame();
    frame.setSize(1000 , 700);
    frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);

    JPanel panel = new JPanel();
    JTextField input = new JTextField(10);
    JTextArea output = new JTextArea(8 , 20);
    output.setEditable(false);
    JButton add = new JButton("add");

    add.addActionListener(e -> {
      if( count < array.length){
       array[count++] = Integer.parseInt(input.getText());
       input.setText("");
       /* این کد برای این است که وقتی مقداری در ورودی قرار دادیم و دکمه را فشار دادیم
       بعد از دریافت مقدار و قرار دادن در یک جمله ارایه در باکس یک مقدار خالی قرار دهد
       به عبارت دیگر باکس رو خالی میکنه که کاربر یک مقدار دیگر بدهد 
      */
      }
      output.setText("");
      for (int i = 0 ; i < count ; ++i)
        output.append(array[i] + "\n");
    });

    panel.add(input);
    panel.add(add);
    panel.add(output);

    frame.add(panel);

    frame.setVisible(true);
  }
}