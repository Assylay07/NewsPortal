package newsportal.observer;

import newsportal.model.Article;
import newsportal.strategy.NotificationStrategy;

public class Subscriber implements Observer {

    private final String name;
    private NotificationStrategy strategy;

    public Subscriber(String name, NotificationStrategy initialStrategy) {
        if (name == null || name.isBlank()) {
            throw new IllegalArgumentException("Subscriber name must not be empty");
        }
        this.name = name.trim();
        this.strategy = initialStrategy;
    }

    public String getName() {
        return name;
    }

    public NotificationStrategy getStrategy() {
        return strategy;
    }

    public void setStrategy(NotificationStrategy strategy) {
        if (strategy == null) {
            throw new IllegalArgumentException("Strategy must not be null");
        }
        this.strategy = strategy;
    }

    @Override
    public void update(Article article) {
        strategy.send(name, article);
    }
}