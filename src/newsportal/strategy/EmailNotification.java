package newsportal.strategy;

import newsportal.model.Article;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;

public class EmailNotification implements NotificationStrategy {

    @Override
    public void send(String recipientName, Article article) {
        String time = LocalDateTime.now().format(DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm:ss"));

        System.out.println("EMAIL Notification");
        System.out.println("To: " + recipientName);
        System.out.println("Date: " + time);
        System.out.println("Subject: " + article.getHeadline());
        System.out.println();
        System.out.println("Hello " + recipientName + ",");
        System.out.println("A new article has been published:");
        System.out.println("Category: " + article.getCategory());
        System.out.println("Headline: " + article.getHeadline());
        System.out.println("------------------------------------");
    }
}
