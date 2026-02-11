//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {
        Notification Email= new EmailNotification();
        Notification SMS = new SMSNotification();
        PushNotification push =new PushNotification("Sumsung 04S");

        push.sendNotification("high");

        Email.sendNotification("welcom to email!");
        SMS.sendNotification("welcome to SMS! ");
        push.sendNotification("welcome to push");

    }
}