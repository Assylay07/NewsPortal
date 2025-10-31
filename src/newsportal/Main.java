package newsportal;


import newsportal.facade.NewsPortalFacade;
import newsportal.factory.NotificationStrategyFactory;
import newsportal.model.Article;
import newsportal.observer.NewsAgency;
import newsportal.observer.Subscriber;
import newsportal.strategy.NotificationStrategy;

import java.util.*;

public class Main {

    private static final Scanner SCANNER = new Scanner(System.in, "UTF-8");

    public static void main(String[] args) {
        NewsAgency agency = new NewsAgency();
        NewsPortalFacade facade = new NewsPortalFacade(agency);
        Map<String, Subscriber> subscriberMap = new LinkedHashMap<>();

        printWelcome();

        boolean running = true;
        while (running) {
            printMenu();
            int option = readInt("Choose option: ");
            switch (option) {
                case 1 -> createSubscriber(facade, subscriberMap);
                case 2 -> listSubscribers(subscriberMap);
                case 3 -> changeSubscriberStrategy(subscriberMap);
                case 4 -> publishArticle(facade);
                case 5 -> unregisterSubscriber(facade, subscriberMap);
                case 6 -> {
                    System.out.println("Exiting. Goodbye!");
                    running = false;
                }
                default -> System.out.println("Invalid option. Try again.");
            }
        }
        SCANNER.close();
    }

    private static void printWelcome() {
        System.out.println("============================================");
        System.out.println("    Interactive News Portal      ");
        System.out.println("============================================");
    }

    private static void printMenu() {
        System.out.println("Menu:");
        System.out.println("1) Create subscriber");
        System.out.println("2) List subscribers");
        System.out.println("3) Change subscriber notification method");
        System.out.println("4) Create & publish article");
        System.out.println("5) Remove subscriber");
        System.out.println("6) Exit");
    }

    private static void createSubscriber(NewsPortalFacade facade, Map<String, Subscriber> map) {
        String name = readLine("Enter subscriber name: ");
        if (map.containsKey(name)) {
            System.out.println("Subscriber with this name already exists.");
            return;
        }
        String type = chooseNotificationType();
        NotificationStrategy strategy = NotificationStrategyFactory.create(type);
        Subscriber subscriber = new Subscriber(name, strategy);
        facade.registerSubscriber(subscriber);
        map.put(name, subscriber);
    }

    private static void listSubscribers(Map<String, Subscriber> map) {
        if (map.isEmpty()) {
            System.out.println("No subscribers registered.");
            return;
        }
        System.out.println("Subscribers:");
        map.values().forEach(s -> System.out.println("- " + s.getName() + " (" + s.getStrategy().getClass().getSimpleName() + ")"));
    }

    private static void changeSubscriberStrategy(Map<String, Subscriber> map) {
        if (map.isEmpty()) {
            System.out.println("No subscribers to change.");
            return;
        }
        String name = readLine("Enter subscriber name to change: ");
        Subscriber s = map.get(name);
        if (s == null) {
            System.out.println("Subscriber not found.");
            return;
        }
        String type = chooseNotificationType();
        NotificationStrategy strategy = NotificationStrategyFactory.create(type);
        s.setStrategy(strategy);
        System.out.println("Updated " + s.getName() + " to " + strategy.getClass().getSimpleName());
    }

    private static void unregisterSubscriber(NewsPortalFacade facade, Map<String, Subscriber> map) {
        if (map.isEmpty()) {
            System.out.println("No subscribers to remove.");
            return;
        }
        String name = readLine("Enter subscriber name to remove: ");
        Subscriber s = map.remove(name);
        if (s != null) {
            facade.unregisterSubscriber(s);
        } else {
            System.out.println("Subscriber not found.");
        }
    }

    private static void publishArticle(NewsPortalFacade facade) {
        String category = readLine("Enter article category: ");
        String headline = readLine("Enter article headline: ");
        String content = readLine("Enter article content (optional): ");
        Article article = new Article.Builder()
                .setCategory(category)
                .setHeadline(headline)
                .setContent(content)
                .build();
        facade.publishArticle(article);
    }

    private static String chooseNotificationType() {
        System.out.println("Choose notification type:");
        System.out.println("1) email");
        System.out.println("2) sms");
        System.out.println("3) push");
        int choice = readInt("Choice: ");
        return switch (choice) {
            case 1 -> "email";
            case 2 -> "sms";
            case 3 -> "push";
            default -> {
                System.out.println("Invalid choice, defaulting to email.");
                yield "email";
            }
        };
    }


    private static String readLine(String prompt) {
        System.out.print(prompt);
        return SCANNER.nextLine().trim();
    }

    private static int readInt(String prompt) {
        while (true) {
            try {
                System.out.print(prompt);
                String line = SCANNER.nextLine().trim();
                return Integer.parseInt(line);
            } catch (NumberFormatException ex) {
                System.out.println("Please enter a valid integer.");
            }
        }
    }
}
