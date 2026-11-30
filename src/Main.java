import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        String cachePath = "menu_cache.json";
        MenuFetcher fetcher = new MenuFetcher();
        LocalDate targetDate = LocalDate.now();

        System.out.println("Fetching Purdue dining menus for " + targetDate + "...");
        List<MenuItem> menuItems = fetcher.fetchAllMenus(targetDate);

        if (menuItems.isEmpty()) {
            System.out.println("Live API unavailable or no menus found. Loading cached menu...");
            menuItems = MenuCache.loadFromFile(cachePath);
        } else {
            MenuCache.saveToFile(cachePath, menuItems);
            System.out.println("Fetched and cached " + menuItems.size() + " items.");
        }

        if (menuItems.isEmpty()) {
            System.out.println("No menu data available to search.");
            return;
        }

        Scanner scanner = new Scanner(System.in);
        while (true) {
            System.out.print("\nEnter a food keyword to search (or 'quit' to exit): ");
            String keyword = scanner.nextLine().trim();

            if (keyword.equalsIgnoreCase("quit")) {
                break;
            }
            if (keyword.isEmpty()) {
                continue;
            }

            // Extra upgrade: Optional dining court filter
            System.out.print("Filter by dining court (Earhart, Ford, Hillenbrand, Wiley, Windsor, or 'all'): ");
            String courtFilter = scanner.nextLine().trim();

            List<MenuItem> matches = new ArrayList<>();
            for (MenuItem item : menuItems) {
                boolean matchesKeyword = item.getName().toLowerCase().contains(keyword.toLowerCase());
                boolean matchesCourt = courtFilter.equalsIgnoreCase("all")
                        || courtFilter.isEmpty()
                        || item.getDiningCourt().equalsIgnoreCase(courtFilter);

                if (matchesKeyword && matchesCourt) {
                    matches.add(item);
                }
            }

            if (matches.isEmpty()) {
                System.out.println("No matches found.");
            } else {
                System.out.println("Found " + matches.size() + " match(es):");
                for (MenuItem item : matches) {
                    System.out.println("  " + item);
                }
            }
        }
        scanner.close();
    }
}