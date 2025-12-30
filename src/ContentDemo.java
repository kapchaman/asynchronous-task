import java.time.Year;
import java.util.ArrayList;
import java.util.List;

public class ContentDemo {
    public static void main(String[] args) {
        List<ContentItem> items = new ArrayList<>();
        items.add(new VideoLecture("Java Basics", 2023, 60, "HD"));
        items.add(new VideoLecture("Advanced OOP", 2024, 45, "4K"));
        items.add(new PodcastEpisode("Tech Talk", 2022, 30, "Joe Rogan"));
        items.add(new PodcastEpisode("Daily News", 2025, 20, "News Host"));

        int currentYear = Year.now().getValue();

        for (ContentItem item : items) {
            System.out.println(item.toString() + " | licenseCost=" + item.getLicenseCost(currentYear));
            if (item instanceof Downloadable downloadable) {
                downloadable.download();
                System.out.println("max downloads/day: " + downloadable.getMaxDownloadsPerDay());
            }
        }
    }
}