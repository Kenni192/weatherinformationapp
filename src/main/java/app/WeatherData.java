package app;

public class WeatherData {
    private String cityName;
    private double temperature;
    private int humidity;
    private double windSpeed;
    private String condition;
    private String iconCode;
    private long sunrise;
    private long sunset;

    public WeatherData(String cityName, double temperature, int humidity, double windSpeed,
                       String condition, String iconCode, long sunrise, long sunset) {
        this.cityName = cityName;
        this.temperature = temperature;
        this.humidity = humidity;
        this.windSpeed = windSpeed;
        this.condition = condition;
        this.iconCode = iconCode;
        this.sunrise = sunrise;
        this.sunset = sunset;
    }

    public String getCityName() { return cityName; }
    public double getTemperature() { return temperature; }
    public int getHumidity() { return humidity; }
    public double getWindSpeed() { return windSpeed; }
    public String getCondition() { return condition; }
    public String getIconCode() { return iconCode; }
    public long getSunrise() { return sunrise; }
    public long getSunset() { return sunset; }
}