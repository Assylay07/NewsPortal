package newsportal.observer;

import newsportal.model.Article;

public interface Subject {
    void registerObserver(Observer o);
    void unregisterObserver(Observer o);
    void notifyObservers(Article article);
}