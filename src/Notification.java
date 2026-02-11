public interface Notification {
    void sendNotification(String message);

    default void SetDefaultPriority(String priority) {

    }
}
