/* جی آپشن پین برای نشان دادن یک پیام ، یک اخطار ، یک ارور ، یا برای گرفتن ورودی از کاربر است 
که به شکل پاپ آپ نشان داده میشود که انواع مختلف با کاربرد های مختف دارد که در پایین بیست میکنم
*/

import javax.swing.*;

public class StepU_JOptionPane {

    public static void main(String[] args) {

        JFrame frame = new JFrame("Main App");
        frame.setSize(400, 300);
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.setLocationRelativeTo(null);
        frame.setVisible(true);

        // 1️⃣ Ask user for username
        String username = JOptionPane.showInputDialog(
                frame,
                "Enter username:",
                "Login",
                JOptionPane.QUESTION_MESSAGE
        );

        // User pressed Cancel or closed dialog
        if (username == null || username.trim().isEmpty()) {
            JOptionPane.showMessageDialog(
                    frame,
                    "Login cancelled",
                    "Info",
                    JOptionPane.INFORMATION_MESSAGE
            );
            return;
        }

        // 2️⃣ Confirm action
        int choice = JOptionPane.showConfirmDialog(
                frame,
                "Continue login as \"" + username + "\"?",
                "Confirm",
                JOptionPane.YES_NO_OPTION,
                JOptionPane.QUESTION_MESSAGE
        );

        if (choice != JOptionPane.YES_OPTION) {
            JOptionPane.showMessageDialog(
                    frame,
                    "Login aborted",
                    "Info",
                    JOptionPane.INFORMATION_MESSAGE
            );
            return;
        }

        // 3️⃣ Fake validation
        if (username.equalsIgnoreCase("admin")) {
            JOptionPane.showMessageDialog(
                    frame,
                    "Welcome Admin!",
                    "Success",
                    JOptionPane.INFORMATION_MESSAGE
            );
        } else {
            JOptionPane.showMessageDialog(
                    frame,
                    "Invalid user!",
                    "Error",
                    JOptionPane.ERROR_MESSAGE
            );
        }
    }
}

/* JOptionPane.showMessageDialog(
    frame,
    "عملیات با موفقیت انجام شد",
    "پیام",
    JOptionPane.INFORMATION_MESSAGE
);
فقط برای نشان دادن پیام است که انواع زیر را دارد
JOptionPane.INFORMATION_MESSAGE
JOptionPane.WARNING_MESSAGE
JOptionPane.ERROR_MESSAGE
JOptionPane.QUESTION_MESSAGE
JOptionPane.PLAIN_MESSAGE


String name = JOptionPane.showInputDialog(
    frame,
    "نام خود را وارد کنید:",
    "ورودی",
    JOptionPane.QUESTION_MESSAGE
);
برای گرفتن ورودی از کاربر است ، اگر کنسل زده شود مقدار نال است


int result = JOptionPane.showConfirmDialog(
    frame,
    "آیا مطمئن هستید؟",
    "تأیید",
    JOptionPane.YES_NO_CANCEL_OPTION,
    JOptionPane.QUESTION_MESSAGE
);
برای گرفتن تایید yes , no , cancel
انواع خروجی ان به صورت
JOptionPane.YES_OPTION
JOptionPane.NO_OPTION
JOptionPane.CANCEL_OPTION
JOptionPane.CLOSED_OPTION


Object[] options = {"خرید", "لغو"};

int result = JOptionPane.showOptionDialog(
    frame,
    "آیا خرید انجام شود؟",
    "فروشگاه",
    JOptionPane.YES_NO_OPTION,
    JOptionPane.QUESTION_MESSAGE,
    null,
    options,
    options[0]
);
این کد پیشرفته ترین انها است و شامل تمامی حالات بالا در یک جا است

massage type ها به صورت
JOptionPane.INFORMATION_MESSAGE   // آبی - اطلاعات
JOptionPane.WARNING_MESSAGE       // زرد - هشدار
JOptionPane.ERROR_MESSAGE         // قرمز - خطا
JOptionPane.QUESTION_MESSAGE      // سؤال
JOptionPane.PLAIN_MESSAGE         // ساده بدون آیکن

option type ها به صورت
JOptionPane.DEFAULT_OPTION
JOptionPane.YES_NO_OPTION
JOptionPane.YES_NO_CANCEL_OPTION
JOptionPane.OK_CANCEL_OPTION
 */