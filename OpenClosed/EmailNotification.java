package SOLID.OpenClosed;

import com.sun.nio.sctp.Association;
import com.sun.nio.sctp.Notification;

public class EmailNotification implements NotificationService {

    @Override
    public void sendMessage(String message) {
        System.out.println(message);
    }
}
