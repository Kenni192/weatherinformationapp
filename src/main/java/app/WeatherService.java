package app;

import com.google.gson.*;

import java.io.IOException;
import java.net.URI;
import java.net.http.HttpClient;
import java.net.http.HttpRequest;
import java.net.http.HttpResponse;
import java.util.ArrayList;
import java.util.List;

public class WeatherService {
    private static final String API_KEY = "960d5ed30ce08e5f0e3285bb0455201c";
    private static final String CURRENT_URL =
            "https://api.openweathermap.org/data/2.5/weather?q=%s&appid=%s&units=%s";
    private static final String FORECAST_URL =
            "https://api.openweathermap.org/data/2.5/forecast?q=%s&appid=%s&units=%s";

    private final HttpClient client = HttpClient.newHttpClient();
    private final Gson gson = new Gson();

    public WeatherData getCurrentWeather(String city, String units) throws IOException, InterruptedException {
        String url = String.format(CURRENT_URL, city, API_KEY, units);
        String body = send(url);
        JsonObject json = JsonParser.parseString(body).getAsJsonObject();

        if (json.has("cod") && !"200".equals(json.get("cod").getAsString())) {
            throw new IllegalArgumentException(json.get("message").getAsString());
        }

        String name = json.get("name").getAsString();
        JsonObject main = json.getAsJsonObject("main");
        JsonObject wind = json.getAsJsonObject("wind");
        JsonArray weather = json.getAsJsonArray("weather");
        JsonObject firstWeather = weather.get(0).getAsJsonObject();
        JsonObject sys = json.getAsJsonObject("sys");

        return new WeatherData(
                name,
                main.get("temp").getAsDouble(),
                main.get("humidity").getAsInt(),
                wind.get("speed").getAsDouble(),
                firstWeather.get("description").getAsString(),
                firstWeather.get("icon").getAsString(),
                sys.get("sunrise").getAsLong(),
                sys.get("sunset").getAsLong()
        );
    }

    public List<ForecastItem> getForecast(String city, String units) throws IOException, InterruptedException {
        String url = String.format(FORECAST_URL, city, API_KEY, units);
        String body = send(url);
        JsonObject json = JsonParser.parseString(body).getAsJsonObject();

        if (json.has("cod") && !"200".equals(json.get("cod").getAsString())) {
            throw new IllegalArgumentException(json.get("message").getAsString());
        }

        List<ForecastItem> forecast = new ArrayList<>();
        JsonArray list = json.getAsJsonArray("list");

        for (int i = 0; i < Math.min(5, list.size()); i++) {
            JsonObject item = list.get(i).getAsJsonObject();
            String dtText = item.get("dt_txt").getAsString();
            JsonObject main = item.getAsJsonObject("main");
            JsonArray weather = item.getAsJsonArray("weather");
            JsonObject w = weather.get(0).getAsJsonObject();

            forecast.add(new ForecastItem(
                    dtText,
                    main.get("temp").getAsDouble(),
                    w.get("description").getAsString(),
                    w.get("icon").getAsString()
            ));
        }
        return forecast;
    }

    private String send(String url) throws IOException, InterruptedException {
        HttpRequest request = HttpRequest.newBuilder()
                .uri(URI.create(url))
                .GET()
                .build();

        HttpResponse<String> response = client.send(request, HttpResponse.BodyHandlers.ofString());
        return response.body();
    }
}