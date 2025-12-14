package SOLID;

import SOLID.OpenClosed.EmailNotification;
import SOLID.OpenClosed.SMSNotification;
import SOLID.SingleResponsibility.Class1;
import SOLID.SingleResponsibility.Class2;
import SOLID.SingleResponsibility.Class3;

public class main {
    public static void main(String[] args) {
        Class1 class1 = new Class1();
        Class2 class2 = new Class2();
        Class3 class3 = new Class3();
        EmailNotification emailNotification = new EmailNotification();
        SMSNotification smsNotification = new SMSNotification();
        class1.firstAction();
        class2.secondAction();
        class3.thirdAction();
        emailNotification.sendMessage("Email sender");
        smsNotification.sendMessage("SMS sender");
    }
}
