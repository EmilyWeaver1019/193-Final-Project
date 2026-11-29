import java.util.ArrayList;
import java.util.List;
import com.google.gson.*;
import java.net.URI;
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
                showGames(getGames(LocalDate.now()));
            } else if (choice.equals("2")) {
                for (int i = 1; i <= 7; i++) {
                    LocalDate futureDate = LocalDate.now().plusDays(i);
                    IO.println("\n=== Games for " + futureDate + " ===");
                    showGames(getGames(futureDate));
                }
            } else if (choice.equals("3")) {
                String team = IO.readln("Team name: ");
                List<String> found = new ArrayList<>();
                for (int i = 0; i < 7; i++) {
                    LocalDate futureDate = LocalDate.now().plusDays(i);
                    List<String> games = getGames(futureDate);
                    for (String game : games) {
                        if (game.toLowerCase().contains(team.toLowerCase())) {
                            found.add(game);
                        }
                    }
                }
                showGames(found);
                if(!found.isEmpty()) {
                    String answer = IO.readln("Favorite " + team + "? (y/n): ");
                    if (answer.equalsIgnoreCase("y")) {
                        boolean already = false;
                        for (String fav : favorites) {
                            if (fav.equalsIgnoreCase(team)) {
                                already = true;
                            }
                        }
                        if(already) {
                            IO.println(team + " is already in your favorites.");
                        } else {
                            favorites.add(team);
                            IO.println(team + " added to favorites.");
                        }
                    }
                }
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
    static List<String> getGames(LocalDate date) {
        List<String> lines = new ArrayList<>();
        try {
            String url = BASE_URL + date.format(DateTimeFormatter.ofPattern("yyyyMMdd"));
            HttpClient client = HttpClient.newHttpClient();
            HttpRequest request = HttpRequest.newBuilder().uri(URI.create(url)).build();
            HttpResponse<String> response = client.send(request, HttpResponse.BodyHandlers.ofString());
            JsonObject json = JsonParser.parseString(response.body()).getAsJsonObject();
            JsonArray events = json.getAsJsonArray("events");
            for (JsonElement event : events) {
                JsonObject game = event.getAsJsonObject();
                JsonObject competitions = game.getAsJsonArray("competitions").get(0).getAsJsonObject();
                String matchup = game.get("name").getAsString();
                ZonedDateTime kickoff = ZonedDateTime.parse(game.get("date").getAsString())
                .withZoneSameInstant(ZoneId.systemDefault());
                String time = kickoff.format(DateTimeFormatter.ofPattern("EEE MMM d, h:mm a"));
                List<String> channels = new ArrayList<>();
                if(competitions.has("broadcats")) {
                    for (JsonElement b : competitions.getAsJsonArray("broadcasts")) {
                        for (JsonElement n : b.getAsJsonObject().getAsJsonArray("names")) {
                            channels.add(n.getAsString());
                        }
                    }
                }
                String channel = channels.isEmpty() ? "No channel listed" : String.join(", ", channels);
                lines.add(time + " | " + matchup + " | " + channel);

            }
        } catch (Exception ex) {
            IO.println("Could not load games" + ex.getMessage());
        }
        return lines;
    }
    static void showGames(List<String> games) {
        if (games.isEmpty()) {
            IO.println("No games found.");
            return;
        }
        List<String> top = new ArrayList<>();
        List<String> rest = new ArrayList<>();
        for (String game : games) {
            boolean isFavorite = false;
            for (String fav : favorites) {
                if (game.toLowerCase().contains(fav.toLowerCase())) {
                    isFavorite = true;
                }
            }
            if (isFavorite) {
                top.add("*" + game);
            } else {
                rest.add(" " + game);
            }
        }
        for(String line : top) {
            IO.println(line);
        }
        for(String line : rest) {
            IO.println(line);
        }
    }

}


