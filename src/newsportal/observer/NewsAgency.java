package newsportal.observer;

import newsportal.model.Article;
import java.util.List;
import java.util.concurrent.CopyOnWriteArrayList;

public class NewsAgency implements Subject {

    private final List<Observer> observers = new CopyOnWriteArrayList<>();

    @Override
    public void registerObserver(Observer o) {
        if (o == null) return;
        observers.add(o);
    }

    @Override
    public void unregisterObserver(Observer o) {
        observers.remove(o);
    }

    @Override
    public void notifyObservers(Article article) {
        for (Observer o : observers) {
            try {
                o.update(article);
            } catch (Exception ex) {
                System.err.println("Failed to notify one subscriber: " + ex.getMessage());
            }
        }
    }

    public int getSubscriberCount() {
        return observers.size();
    }
}
