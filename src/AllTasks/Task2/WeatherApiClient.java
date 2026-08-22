package AllTasks.Task2;
import java.net.URI;
import java.net.http.HttpClient;
import java.net.http.HttpRequest;
import java.net.http.HttpResponse;
import java.net.http.HttpResponse.BodyHandlers;
import java.time.Duration;

/**
 * REST API Client for EliteTechIntern -Task 2
 */
public class WeatherApiClient {

    // Rampur, UP Coordinates
    private static final String API_URL = "https://api.open-meteo.com/v1/forecast?latitude=28.8097&longitude=79.0266&current_weather=true";

    public static void main(String[] args) {
        HttpClient client = HttpClient.newBuilder()
                .connectTimeout(Duration.ofSeconds(10))
                .build();

        HttpRequest request = HttpRequest.newBuilder()
                .uri(URI.create(API_URL))
                .GET()
                .header("Accept", "application/json")
                .build();

        try {
            System.out.println("Fetching weather data from REST API...\n");
            HttpResponse<String> response = client.send(request, BodyHandlers.ofString());

            if (response.statusCode() == 200) {
                parseAndDisplayWeather(response.body());
            } else {
                System.out.println("Failed to fetch data. HTTP Status Code: " + response.statusCode());
            }
        } catch (Exception e) {
            System.err.println("Error executing HTTP request: " + e.getMessage());
        }
    }

    private static void parseAndDisplayWeather(String jsonResponse) {
        System.out.println("        CURRENT WEATHER REPORT            ");
        // Locate current_weather object inside JSON response
        int cwIndex = jsonResponse.indexOf("\"current_weather\":");
        String currentData = (cwIndex != -1) ? jsonResponse.substring(cwIndex) : jsonResponse;

        String temp = extractJsonValue(currentData, "temperature");
        String windSpeed = extractJsonValue(currentData, "windspeed");
        String windDirection = extractJsonValue(currentData, "winddirection");
        String time = extractJsonValue(currentData, "time");

        System.out.printf(" Location: Rampur, UP (28.8097° N, 79.0266° E)\n");
        System.out.printf(" Timestamp : %s\n", time);
        System.out.printf(" Temperature : %s °C\n", temp);
        System.out.printf(" Wind Speed : %s km/h\n", windSpeed);
        System.out.printf(" Wind Direction : %s°\n", windDirection);
    }

    private static String extractJsonValue(String json, String key) {
        String searchKey = "\"" + key + "\":";
        int startIndex = json.indexOf(searchKey);
        if (startIndex == -1) return "N/A";

        startIndex += searchKey.length();

        int endIndex = json.length();
        for (int i = startIndex; i < json.length(); i++) {
            char c = json.charAt(i);
            if (c == ',' || c == '}') {
                endIndex = i;
                break;
            }
        }

        return json.substring(startIndex, endIndex).replace("\"", "").trim();
    }
}