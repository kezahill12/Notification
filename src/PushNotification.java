public class PushNotification implements Notification {
    private String deviceId;
    private String priority;

    public PushNotification(String deviceId) {
        this.deviceId = deviceId;
    }

      @Override
      public void sendNotification(String message) {
          System.out.println("sending push to device " + deviceId + ":" + message + "[Priority: " + priority + "]");
      }

      public void seyDefaultPriority(String priority){
        this.priority=priority;

      }
}
