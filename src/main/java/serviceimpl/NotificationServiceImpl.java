package serviceimpl;


import dao.NotificationDAO;
import model.Notification;
import repository.NotificationRepository;
import service.NotificationService;

import java.util.List;

public class NotificationServiceImpl implements NotificationService {

    private final NotificationDAO notificationDAO = new NotificationRepository();

    @Override
    public boolean notifyUser(Notification notification) {
        return notificationDAO.saveNotification(notification);
    }

    @Override
    public List<Notification> getNotifications(int userId) {
        return notificationDAO.findNotificationsByUser(userId);
    }

    @Override
    public int getUnreadCount(int userId) {
        return notificationDAO.countUnreadNotifications(userId);
    }
}

