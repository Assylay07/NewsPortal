package newsportal.facade;

import newsportal.model.Article;
import newsportal.observer.NewsAgency;
import newsportal.observer.Subscriber;


public class NewsPortalFacade {

    private final NewsAgency agency;

    public NewsPortalFacade(NewsAgency agency) {
        this.agency = agency;
    }

    public void registerSubscriber(Subscriber subscriber) {
        agency.registerObserver(subscriber);
        System.out.println("Subscriber registered: " + subscriber.getName());
    }

    public void unregisterSubscriber(Subscriber subscriber) {
        agency.unregisterObserver(subscriber);
        System.out.println("Subscriber unregistered: " + subscriber.getName());
    }

    public void publishArticle(Article article) {
        printPublicationHeader(article);
        agency.notifyObservers(article);
        printPublicationFooter();
    }

    private void printPublicationHeader(Article article) {
        System.out.println();
        System.out.println("==================================================");
        System.out.println("📰  NEW ARTICLE PUBLISHED");
        System.out.println("Category: " + article.getCategory());
        System.out.println("Headline: " + article.getHeadline());
        System.out.println("==================================================");
    }

    private void printPublicationFooter() {
        System.out.println("All subscribers notified (" + agency.getSubscriberCount() + ").");
        System.out.println();
    }
}
