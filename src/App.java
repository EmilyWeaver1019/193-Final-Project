import java.util.ArrayList;
import java.util.List;
import com.google.gson.*;
import java.net.http.HttpClient;
import java.net.http.HttpRequest;
import java.net.http.HttpResponse;
import java.time.*;
import java.time.format.DateTimeFormatter;
import java.util.*;

public class App {
    static final String BASE_URL = "https://site.api.espn.com/apis/site/v2/sports/football/nfl/scoreboard?dates=";
    static List<String> favorites = new ArrayList<>();
    public static void main(String[] args) {
        while (true) {
            IO.println("\n=== NFL Game Finder ===");
            IO.println("1) Today's games");
            IO.println("2) Future games");
            IO.println("3) Search for teams");
            IO.println("4) Favorite teams");
            IO.println("5) Exit");
            String choice = IO.readln("Selection: ");
            if (choice.equals("1")) {
                showGames(getGames(LocalDate.now().toString()));
            } else if (choice.equals("2")) {
                for (int i = 1; i <= 7; i++) {
                    LocalDate futureDate = LocalDate.now().plusDays(i);
                    IO.println("\n=== Games for " + futureDate + " ===");
                    showGames(getGames(futureDate.toString()));
                }
            } else if (choice.equals("3")) {
                String team = IO.readln("Team name: ");
                List<String> found = new ArrayList<>();
                for (int i = 0; i < 7; i++) {
                    LocalDate futureDate = LocalDate.now().plusDays(i);
                    List<String> games = getGames(futureDate.toString());
                    for (String game : games) {
                        if (game.toLowerCase().contains(team.toLowerCase())) {
                            found.add(game);
                        }
                    }
                }
                showGames(found);
            } else if (choice.equals("4")) {
                if (favorites.isEmpty()) {
                    IO.println("No favorite teams added yet.");
                } else {
                    IO.println("\n=== Favorite Teams ===");
                    for (String favorite : favorites) {
                        IO.println(favorite);
                    }
                }
            } else if (choice.equals("5")) {
                IO.println("Goodbye!");
                break;
            } else {
                IO.println("Invalid selection. Please try again.");
            }
        }

    }
}


