package dao;


import model.Notification;
import java.util.List;

public interface NotificationDAO {

    boolean saveNotification(Notification notification);

    List<Notification> findNotificationsByUser(int userId);

    int countUnreadNotifications(int userId);
}

