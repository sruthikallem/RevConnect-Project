package service;



import model.Notification;
import java.util.List;

public interface NotificationService {

    boolean notifyUser(Notification notification);

    List<Notification> getNotifications(int userId);

    int getUnreadCount(int userId);
}

