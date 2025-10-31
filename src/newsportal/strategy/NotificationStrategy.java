package newsportal.strategy;

import newsportal.model.Article;

public interface NotificationStrategy {
    void send(String recipientName, Article article);
}