package newsportal.strategy;

import newsportal.model.Article;

public class PushNotification implements NotificationStrategy {

    @Override
    public void send(String recipientName, Article article) {
        System.out.println("PUSH Notification for: " + recipientName);
        System.out.println(article.getHeadline() + " [" + article.getCategory() + "]");
        System.out.println("Tap to read more...");
        System.out.println("------------------------------------");
    }
}