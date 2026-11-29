import java.net.URI;
import java.net.http.HttpClient;
import java.net.http.HttpRequest;
import java.net.http.HttpResponse;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

public class Main {
    public static void main(String[] args) {
        // Grab the API key from environment variables so it's not hardcoded in GitHub
        String apiKey = System.getenv("FINNHUB_API_KEY");
        if (apiKey == null || apiKey.isBlank()) {
            System.out.println("Error: FINNHUB_API_KEY environment variable is not set.");
            System.out.println("Set it in PowerShell using: $Env:FINNHUB_API_KEY = \"your_key_here\"");
            return;
        }

        Scanner scanner = new Scanner(System.in);
        HttpClient client = HttpClient.newHttpClient();

        // Keep looping so the user can check multiple stocks without restarting
        while (true) {
            System.out.print("\nEnter stock ticker (or type QUIT to exit): ");
            String ticker = scanner.nextLine().trim().toUpperCase();

            if (ticker.equals("QUIT")) {
                System.out.println("Exiting Stock Sentiment Scanner. Goodbye!");
                break;
            }

            if (ticker.isEmpty()) {
                System.out.println("Error: Ticker cannot be empty.");
                continue;
            }

            System.out.println("Fetching live news headlines for " + ticker + "...");

            // Build the Finnhub API URL for the past 7 days of company news
            LocalDate today = LocalDate.now();
            LocalDate weekAgo = today.minusDays(7);
            String url = String.format(
                "https://finnhub.io/api/v1/company-news?symbol=%s&from=%s&to=%s&token=%s",
                ticker, weekAgo, today, apiKey
            );

            try {
                // Send the GET request to Finnhub
                HttpRequest request = HttpRequest.newBuilder()
                    .uri(URI.create(url))
                    .GET()
                    .build();

                HttpResponse<String> response = client.send(request, HttpResponse.BodyHandlers.ofString());

                // 200 means the request worked
                if (response.statusCode() == 200) {
                    List<String> headlines = parseHeadlines(response.body());

                    if (headlines.isEmpty()) {
                        System.out.println("No recent news headlines found for " + ticker + ".");
                        continue;
                    }

                    System.out.println("Analyzed " + headlines.size() + " recent headlines.\n");
                    int score = calculateSentiment(headlines);
                    displayResults(ticker, score);
                } else {
                    System.out.println("API Error: Received HTTP status " + response.statusCode() + ". Check your API key or ticker.");
                }
            } catch (Exception e) {
                System.out.println("Network error occurred: " + e.getMessage());
            }
        }

        scanner.close();
    }

    // Pulls all the "headline" values out of the raw JSON response using regex
    // so we don't need external JSON libraries
    public static List<String> parseHeadlines(String jsonBody) {
        List<String> extracted = new ArrayList<>();
        Pattern pattern = Pattern.compile("\"headline\":\"(.*?)\"");
        Matcher matcher = pattern.matcher(jsonBody);

        while (matcher.find()) {
            // Fix escaped quotes in the JSON text
            String cleanHeadline = matcher.group(1).replace("\\\"", "\"");
            extracted.add(cleanHeadline);
        }
        return extracted;
    }

    // Loops through each headline and adds/subtracts points based on financial keywords
    public static int calculateSentiment(List<String> headlines) {
        List<String> positiveWords = List.of(
            "surge", "growth", "record", "profit", "bullish", "gain",
            "beat", "rally", "upgrade", "soar", "dividend", "strong"
        );
        List<String> negativeWords = List.of(
            "fall", "loss", "fear", "delay", "decline", "bearish", "volatility",
            "miss", "slump", "downgrade", "lawsuit", "drop", "debt", "weak"
        );

        int score = 0;

        for (String headline : headlines) {
            // Lowercase everything and strip out punctuation so words match cleanly
            String lowerHeadline = headline.toLowerCase();
            String[] words = lowerHeadline.replaceAll("[^a-zA-Z ]", "").split("\\s+");

            for (String word : words) {
                if (positiveWords.contains(word)) {
                    score++;
                } else if (negativeWords.contains(word)) {
                    score--;
                }
            }
        }
        return score;
    }

    // Prints out the final score and overall market rating
    public static void displayResults(String ticker, int score) {
        System.out.println("--- Sentiment Analysis Report for " + ticker + " ---");
        System.out.println("Aggregate Score: " + score);

        String rating;
        if (score > 0) {
            rating = "BULLISH";
        } else if (score < 0) {
            rating = "BEARISH";
        } else {
            rating = "NEUTRAL";
        }
        System.out.println("Market Rating: " + rating);
    }
}