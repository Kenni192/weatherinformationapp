package app;

public class WeatherIconUtil {
    public static String iconUrl(String iconCode) {
        return "https://openweathermap.org/img/wn/" + iconCode + "@2x.png";
    }

    public static String backgroundStyle(long sunrise, long sunset) {
        long now = System.currentTimeMillis() / 1000;
        if (now >= sunrise && now < sunset) {
            return "-fx-background-color: linear-gradient(to bottom, #87CEEB, #FFFFFF);";
        }
        return "-fx-background-color: linear-gradient(to bottom, #1E3C72, #2A5298);";
    }
}