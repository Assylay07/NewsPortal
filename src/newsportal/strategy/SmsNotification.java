package newsportal.strategy;

import newsportal.model.Article;
import java.time.LocalTime;
import java.time.format.DateTimeFormatter;

public class SmsNotification implements NotificationStrategy {

    @Override
    public void send(String recipientName, Article article) {
        String time = LocalTime.now().format(DateTimeFormatter.ofPattern("HH:mm:ss"));

        System.out.println("SMS to: " + recipientName);
        System.out.println("Time: " + time);
        System.out.println("Headline: " + article.getHeadline());
        System.out.println("Category: " + article.getCategory());
        System.out.println("------------------------------------");
    }
}
