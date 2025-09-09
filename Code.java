import java.util.*;

class Plan {
    private int planId;
    private String name;
    private double monthlyPrice;
    private int screens;
    private String quality;

    public Plan(int planId, String name, double monthlyPrice, int screens, String quality) {
        this.planId = planId;
        this.name = name;
        this.monthlyPrice = monthlyPrice;
        this.screens = screens;
        this.quality = quality;
    }

    public int getPlanId() { return planId; }
    public String getName() { return name; }
    public double getMonthlyPrice() { return monthlyPrice; }
    public int getScreens() { return screens; }
    public String getQuality() { return quality; }

    public void updatePrice(double price) { this.monthlyPrice = price; }
    public void updateQuality(String quality) { this.quality = quality; }

    @Override
    public String toString() {
        return name + " Plan (" + quality + ", ₹" + monthlyPrice + ")";
    }
}

class Content {
    protected int contentId;
    protected String title;
    protected String type;
    protected double rating;

    public Content(int contentId, String title, String type, double rating) {
        this.contentId = contentId;
        this.title = title;
        this.type = type;
        this.rating = rating;
    }

    public int getContentId() { return contentId; }
    public String getTitle() { return title; }
    public String getType() { return type; }
    public double getRating() { return rating; }

    public void updateRating(double rating) { this.rating = rating; }

    public void play() {
        System.out.println("Playing content: " + title);
    }

    @Override
    public String toString() {
        return title + " (" + type + ", ⭐" + rating + ")";
    }
}

class Movie extends Content {
    private int duration;

    public Movie(int id, String title, double rating, int duration) {
        super(id, title, "Movie", rating);
        this.duration = duration;
    }

    @Override
    public void play() {
        System.out.println("Playing Movie: " + title + " [" + duration + " mins]");
    }
}

class Series extends Content {
    private int episodes;

    public Series(int id, String title, double rating, int episodes) {
        super(id, title, "Series", rating);
        this.episodes = episodes;
    }

    @Override
    public void play() {
        System.out.println("Playing Series: " + title + " [" + episodes + " episodes]");
    }
}

class User {
    private int userId;
    private String name;
    private String email;
    private Plan activePlan;
    private List<Content> watchlist = new ArrayList<>();
    private List<Content> history = new ArrayList<>();

    public User(int userId, String name, String email) {
        this.userId = userId;
        this.name = name;
        this.email = email;
    }

    public void subscribe(Plan plan) {
        this.activePlan = plan;
        System.out.println(name + " subscribed to " + plan);
    }

    public void addToWatchlist(Content content) {
        watchlist.add(content);
        System.out.println(content.getTitle() + " added to watchlist.");
    }

    public void playContent(Content content) {
        content.play();
        history.add(content);
    }

    public void showHistory() {
        System.out.println("Watch History for " + name + ":");
        for (Content c : history) {
            System.out.println(" - " + c);
        }
    }
}

class StreamingService {
    private List<User> users = new ArrayList<>();
    private List<Plan> plans = new ArrayList<>();
    private List<Content> contents = new ArrayList<>();

    public void addUser(User user) { users.add(user); }
    public void addPlan(Plan plan) { plans.add(plan); }
    public void addContent(Content content) { contents.add(content); }

    public void recommend(String type) {
        System.out.println("Recommended " + type + ":");
        for (Content c : contents) {
            if (c.getType().equalsIgnoreCase(type)) {
                System.out.println(" - " + c);
            }
        }
    }

    public void recommend(double minRating) {
        System.out.println("Recommended (Rating >= " + minRating + "):");
        for (Content c : contents) {
            if (c.getRating() >= minRating) {
                System.out.println(" - " + c);
            }
        }
    }
}

public class StreamingAppMain {
    public static void main(String[] args) {
        StreamingService service = new StreamingService();

        Plan basic = new Plan(1, "Basic", 199, 1, "SD");
        Plan premium = new Plan(2, "Premium", 499, 4, "4K");
        service.addPlan(basic);
        service.addPlan(premium);

        Content movie1 = new Movie(101, "Inception", 4.8, 148);
        Content series1 = new Series(201, "Dark", 4.9, 26);
        service.addContent(movie1);
        service.addContent(series1);

        User user1 = new User(1, "Alice", "alice@mail.com");
        user1.subscribe(premium);
        service.addUser(user1);

        user1.addToWatchlist(movie1);
        user1.playContent(movie1);
        user1.playContent(series1);

        user1.showHistory();

        service.recommend("Movie");
        service.recommend(4.8);
    }
}
